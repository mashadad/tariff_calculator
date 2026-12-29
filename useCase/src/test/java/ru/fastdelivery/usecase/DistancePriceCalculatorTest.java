package ru.fastdelivery.usecase;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import ru.fastdelivery.domain.common.currency.Currency;
import ru.fastdelivery.domain.common.currency.CurrencyFactory;
import ru.fastdelivery.domain.common.distance.Distance;
import ru.fastdelivery.domain.common.price.Price;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

class DistancePriceCalculatorTest {

    final Currency currency = new CurrencyFactory(code -> true).create("RUB");
    final DistancePriceCalculator calculator = new DistancePriceCalculator();

    @ParameterizedTest(name = "base price = {0}, distance = {1} km -> {2}")
    @CsvSource({
            "345, 500, 383.34",
            "788.23, 200, 788.23",
            "345, 450, 345.00",
            "345, 900, 690.00",
            "100.001, 0, 100.01"
    })
    @DisplayName("Price with distance -> base price for every 450 km, rounded up to cents")
    void whenCalculatePrice_thenBasePriceForEvery450Km(
            BigDecimal basePrice, BigDecimal kilometers, BigDecimal expected) {
        var actual = calculator.calc(new Price(basePrice, currency), new Distance(kilometers));

        assertThat(actual.amount()).isEqualByComparingTo(expected);
        assertThat(actual.currency()).isEqualTo(currency);
    }
}