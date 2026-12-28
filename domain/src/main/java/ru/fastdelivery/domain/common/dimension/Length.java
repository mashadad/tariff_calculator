package ru.fastdelivery.domain.common.dimension;

import java.math.BigInteger;

/**
 * Length in millimeters.
 *
 * @param millimeters length value, cannot be negative
 */
public record Length(BigInteger millimeters) {

    public Length {
        if (millimeters == null) {
            throw new IllegalArgumentException("Length must be specified!");
        }
        if (millimeters.signum() < 0) {
            throw new IllegalArgumentException("Length cannot be below Zero!");
        }
    }

    public static Length fromMillimeters(long millimeters) {
        return new Length(BigInteger.valueOf(millimeters));
    }

    public boolean isLongerThan(Length other) {
        return millimeters.compareTo(other.millimeters) > 0;
    }

    /**
     * Rounds the length up to a multiple of the step, for example 345 mm with a 50 mm step
     * becomes 350 mm.
     */
    public Length roundUpToMultipleOf(Length step) {
        var stepMillimeters = step.millimeters;
        var rounded = millimeters
                .add(stepMillimeters)
                .subtract(BigInteger.ONE)
                .divide(stepMillimeters)
                .multiply(stepMillimeters);
        return new Length(rounded);
    }
}