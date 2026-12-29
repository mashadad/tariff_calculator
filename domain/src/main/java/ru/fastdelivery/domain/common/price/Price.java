package ru.fastdelivery.domain.common.price;

import ru.fastdelivery.domain.common.currency.Currency;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Price in a currency.
 *
 * @param amount   price value
 * @param currency price currency
 */
public record Price(
        BigDecimal amount,
        Currency currency) {

    private static final int CENTS_SCALE = 2;

    public Price {
        if (isLessThanZero(amount)) {
            throw new IllegalArgumentException("Price Amount cannot be below Zero!");
        }
    }

    private static boolean isLessThanZero(BigDecimal price) {
        return BigDecimal.ZERO.compareTo(price) > 0;
    }

    public Price multiply(BigDecimal amount) {
        return new Price(this.amount.multiply(amount), this.currency);
    }

    /**
     * Divides the price and rounds the result up to cents (kopecks).
     */
    public Price divideRoundingUpToCents(BigDecimal divisor) {
        var result = this.amount.divide(divisor, CENTS_SCALE, RoundingMode.CEILING);
        return new Price(result, this.currency);
    }

    /**
     * Rounds the price up to cents (kopecks).
     */
    public Price roundUpToCents() {
        return new Price(amount.setScale(CENTS_SCALE, RoundingMode.CEILING), currency);
    }

    public Price max(Price price) {
        if (!currency.equals(price.currency)) {
            throw new IllegalArgumentException("Cannot compare Prices in difference Currency!");
        }
        return new Price(this.amount.max(price.amount), this.currency);
    }
}