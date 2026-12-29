package ru.fastdelivery.domain.common.distance;

import java.math.BigDecimal;

/**
 * Distance in kilometers.
 *
 * @param kilometers distance value, cannot be negative
 */
public record Distance(BigDecimal kilometers) {

    public Distance {
        if (kilometers == null) {
            throw new IllegalArgumentException("Distance must be specified!");
        }
        if (kilometers.signum() < 0) {
            throw new IllegalArgumentException("Distance cannot be below Zero!");
        }
    }

    public boolean isLongerThan(Distance other) {
        return kilometers.compareTo(other.kilometers) > 0;
    }
}