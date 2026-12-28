package ru.fastdelivery.domain.common.volume;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;

/**
 * Volume in cubic meters.
 *
 * @param cubicMeters volume value, cannot be negative
 */
public record Volume(BigDecimal cubicMeters) {

    private static final int SCALE = 4;
    private static final BigDecimal CUBIC_MILLIMETERS_IN_CUBIC_METER =
            BigDecimal.valueOf(1_000_000_000L);

    public Volume {
        if (cubicMeters == null) {
            throw new IllegalArgumentException("Volume must be specified!");
        }
        if (cubicMeters.signum() < 0) {
            throw new IllegalArgumentException("Volume cannot be below Zero!");
        }
    }

    public static Volume zero() {
        return new Volume(BigDecimal.ZERO);
    }

    /**
     * Converts cubic millimeters to cubic meters rounded to four decimal places.
     */
    public static Volume fromCubicMillimeters(BigInteger cubicMillimeters) {
        var cubicMeters = new BigDecimal(cubicMillimeters)
                .divide(CUBIC_MILLIMETERS_IN_CUBIC_METER, SCALE, RoundingMode.HALF_UP);
        return new Volume(cubicMeters);
    }

    public Volume add(Volume other) {
        return new Volume(cubicMeters.add(other.cubicMeters));
    }
}