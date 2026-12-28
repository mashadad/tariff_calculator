package ru.fastdelivery.usecase;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.fastdelivery.domain.common.currency.Currency;
import ru.fastdelivery.domain.common.currency.CurrencyFactory;
import ru.fastdelivery.domain.common.price.Price;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class VolumePriceCalculatorTest {

    final VolumePriceProvider volumePriceProvider = mock(VolumePriceProvider.class);
    final Currency currency = new CurrencyFactory(code -> true).create("RUB");
    final VolumePriceCalculator calculator = new VolumePriceCalculator(volumePriceProvider);

    @Test
    @DisplayName("Price by volume -> cost per cubic meter multiplied by normalized volume")
    void whenCalculatePrice_thenCostPerCubicMeterMultipliedByVolume() {
        var costPerCubicMeter = new Price(BigDecimal.valueOf(30_000), currency);
        when(volumePriceProvider.costPerCubicMeter()).thenReturn(costPerCubicMeter);
        var shipment = TestShipments.shipment(currency, 4564, 345, 589, 234);

        var actual = calculator.calc(shipment);

        assertThat(actual.amount()).isEqualByComparingTo(new BigDecimal("1575"));
        assertThat(actual.currency()).isEqualTo(currency);
    }
}