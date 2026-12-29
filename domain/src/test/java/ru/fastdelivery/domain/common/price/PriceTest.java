package ru.fastdelivery.domain.common.price;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.fastdelivery.domain.common.currency.Currency;
import ru.fastdelivery.domain.common.currency.CurrencyFactory;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class PriceTest {

    final Currency currency = new CurrencyFactory(code -> true).create("RUB");


    @Test
    void whenAmountBelowZero_thenException() {
        var amount = BigDecimal.valueOf(-1);
        assertThatThrownBy(() -> new Price(amount, currency))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void multiply() {
        var price = new Price(BigDecimal.valueOf(10), currency);
        var pieces = new BigDecimal("2.54");
        var expected = new Price(BigDecimal.valueOf(25.4), currency);

        var actualPrice = price.multiply(pieces);

        assertThat(actualPrice.amount()).isEqualByComparingTo(expected.amount());
        assertThat(actualPrice.currency()).isEqualTo(expected.currency());
    }

    @Test
    void max() {
        var price = new Price(BigDecimal.valueOf(10), currency);
        var moreThanPrice = new Price(BigDecimal.valueOf(100), currency);

        var actualMax = price.max(moreThanPrice);

        assertThat(actualMax).isEqualTo(moreThanPrice);
    }

    @Test
    void maxWithDifferentCurrency_thenException() {
        var price = new Price(BigDecimal.valueOf(10), currency);
        var moreThanPrice = new Price(BigDecimal.valueOf(100),
                new CurrencyFactory(code -> true).create("USD"));

        assertThatThrownBy(() -> price.max(moreThanPrice))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("Rounding up to cents -> next cent")
    void whenRoundUpToCents_thenNextCent() {
        var price = new Price(new BigDecimal("383.3333333"), currency);

        var actual = price.roundUpToCents();

        assertThat(actual.amount()).isEqualByComparingTo(new BigDecimal("383.34"));
    }

    @Test
    @DisplayName("Rounding up a whole number of cents -> value unchanged")
    void whenRoundUpWholeCents_thenUnchanged() {
        var price = new Price(new BigDecimal("788.23"), currency);

        var actual = price.roundUpToCents();

        assertThat(actual.amount()).isEqualByComparingTo(new BigDecimal("788.23"));
    }

    @Test
    @DisplayName("Division rounding up to cents -> next cent")
    void whenDivideRoundingUpToCents_thenNextCent() {
        var price = new Price(BigDecimal.valueOf(172_500), currency);

        var actual = price.divideRoundingUpToCents(BigDecimal.valueOf(450));

        assertThat(actual.amount()).isEqualByComparingTo(new BigDecimal("383.34"));
        assertThat(actual.currency()).isEqualTo(currency);
    }
}