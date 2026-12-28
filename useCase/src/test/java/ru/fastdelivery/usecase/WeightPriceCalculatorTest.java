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

class WeightPriceCalculatorTest {

    final WeightPriceProvider weightPriceProvider = mock(WeightPriceProvider.class);
    final Currency currency = new CurrencyFactory(code -> true).create("RUB");
    final WeightPriceCalculator calculator = new WeightPriceCalculator(weightPriceProvider);

    @Test
    @DisplayName("Price by weight -> cost per kg multiplied by kilograms")
    void whenCalculatePrice_thenCostPerKgMultipliedByKilograms() {
        var costPerKg = new Price(BigDecimal.valueOf(400), currency);
        when(weightPriceProvider.costPerKg()).thenReturn(costPerKg);
        var shipment = TestShipments.shipment(currency, 4564, 345, 589, 234);

        var actual = calculator.calc(shipment);

        assertThat(actual.amount()).isEqualByComparingTo(new BigDecimal("1825.6"));
        assertThat(actual.currency()).isEqualTo(currency);
    }
}