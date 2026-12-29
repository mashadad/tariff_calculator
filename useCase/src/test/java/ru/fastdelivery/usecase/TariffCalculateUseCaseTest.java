package ru.fastdelivery.usecase;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import ru.fastdelivery.domain.common.currency.Currency;
import ru.fastdelivery.domain.common.currency.CurrencyFactory;
import ru.fastdelivery.domain.common.price.Price;

import java.math.BigDecimal;
import java.math.RoundingMode;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class TariffCalculateUseCaseTest {

    final WeightPriceCalculator weightPriceCalculator = mock(WeightPriceCalculator.class);
    final VolumePriceCalculator volumePriceCalculator = mock(VolumePriceCalculator.class);
    final WeightPriceProvider weightPriceProvider = mock(WeightPriceProvider.class);
    final Currency currency = new CurrencyFactory(code -> true).create("RUB");

    final TariffCalculateUseCase tariffCalculateUseCase = new TariffCalculateUseCase(
            weightPriceCalculator, volumePriceCalculator, new DistancePriceCalculator(),
            weightPriceProvider);

    @ParameterizedTest(name = "weight = {0}, volume = {1}, minimal = {2} -> {3}")
    @CsvSource({
            "1825.6, 1575, 350, 1825.60",
            "1000, 1575, 350, 1575.00",
            "100, 200, 350, 350.00",
            "100.001, 50, 10, 100.01"
    })
    @DisplayName("Short distance -> maximum of the prices by weight, volume and the minimal one")
    void whenShortDistance_thenMaximumOfPrices(
            BigDecimal weightPrice, BigDecimal volumePrice, BigDecimal minimal,
            BigDecimal expected) {
        mockPrices(weightPrice, volumePrice, minimal);
        var shipment = TestShipments.shipment(currency, 1000, 100, 100, 100);

        var actual = tariffCalculateUseCase.calc(shipment);

        assertThat(actual.amount()).isEqualByComparingTo(expected);
        assertThat(actual.currency()).isEqualTo(currency);
    }

    @Test
    @DisplayName("Distance longer than 450 km -> base price multiplied by distance / 450")
    void whenLongDistance_thenBasePriceMultipliedByDistance() {
        mockPrices(BigDecimal.valueOf(1000), BigDecimal.valueOf(500), BigDecimal.valueOf(350));
        var shipment = TestShipments.shipment(currency, 1000, 100, 100, 100,
                TestShipments.KURGAN, TestShipments.OMSK);

        var actual = tariffCalculateUseCase.calc(shipment);

        assertThat(actual.amount()).isEqualByComparingTo(
                BigDecimal.valueOf(1000)
                        .multiply(shipment.distance().kilometers())
                        .divide(BigDecimal.valueOf(450), 2, RoundingMode.CEILING));
        assertThat(actual.amount()).isBetween(new BigDecimal("1139"), new BigDecimal("1140"));
    }

    @Test
    @DisplayName("Minimal price -> taken from the provider")
    void whenMinimalPrice_thenSuccess() {
        BigDecimal minimalValue = BigDecimal.TEN;
        var minimalPrice = new Price(minimalValue, currency);
        when(weightPriceProvider.minimalPrice()).thenReturn(minimalPrice);

        var actual = tariffCalculateUseCase.minimalPrice();

        assertThat(actual).isEqualTo(minimalPrice);
    }

    private void mockPrices(BigDecimal weightPrice, BigDecimal volumePrice, BigDecimal minimal) {
        when(weightPriceCalculator.calc(any())).thenReturn(new Price(weightPrice, currency));
        when(volumePriceCalculator.calc(any())).thenReturn(new Price(volumePrice, currency));
        when(weightPriceProvider.minimalPrice()).thenReturn(new Price(minimal, currency));
    }
}