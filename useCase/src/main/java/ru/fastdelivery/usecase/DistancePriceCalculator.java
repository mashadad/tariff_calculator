package ru.fastdelivery.usecase;

import ru.fastdelivery.domain.common.distance.Distance;
import ru.fastdelivery.domain.common.price.Price;

import java.math.BigDecimal;

/**
 * Calculates the shipping price taking the distance into account: the base price is charged
 * for every 450 km, but not for less than 450 km.
 */
public class DistancePriceCalculator {

    private static final Distance MINIMAL_DISTANCE = new Distance(BigDecimal.valueOf(450));

    /**
     * Returns base price * distance / 450 km rounded up to cents, or the base price if the
     * distance is not longer than 450 km.
     */
    public Price calc(Price basePrice, Distance distance) {
        if (!distance.isLongerThan(MINIMAL_DISTANCE)) {
            return basePrice.roundUpToCents();
        }
        return basePrice
                .multiply(distance.kilometers())
                .divideRoundingUpToCents(MINIMAL_DISTANCE.kilometers());
    }
}