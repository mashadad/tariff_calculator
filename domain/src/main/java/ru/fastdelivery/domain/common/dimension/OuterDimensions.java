package ru.fastdelivery.domain.common.dimension;

import ru.fastdelivery.domain.common.volume.Volume;

/**
 * Outer dimensions of a package.
 *
 * @param length package length
 * @param width package width
 * @param height package height
 */
public record OuterDimensions(Length length, Length width, Length height) {

    private static final Length MAX_DIMENSION = Length.fromMillimeters(1500);
    private static final Length ROUNDING_STEP = Length.fromMillimeters(50);

    public OuterDimensions {
        checkDimension(length, "length");
        checkDimension(width, "width");
        checkDimension(height, "height");
    }

    private static void checkDimension(Length dimension, String name) {
        if (dimension == null) {
            throw new IllegalArgumentException("Package " + name + " must be specified!");
        }
        if (dimension.isLongerThan(MAX_DIMENSION)) {
            throw new IllegalArgumentException("Package " + name + " cannot be longer than "
                    + MAX_DIMENSION.millimeters() + " mm!");
        }
    }

    /**
     * Returns the dimensions rounded up to a multiple of 50 mm.
     */
    public OuterDimensions normalized() {
        return new OuterDimensions(
                length.roundUpToMultipleOf(ROUNDING_STEP),
                width.roundUpToMultipleOf(ROUNDING_STEP),
                height.roundUpToMultipleOf(ROUNDING_STEP));
    }

    /**
     * Calculates the volume of the normalized dimensions.
     */
    public Volume volume() {
        var normalized = normalized();
        var cubicMillimeters = normalized.length.millimeters()
                .multiply(normalized.width.millimeters())
                .multiply(normalized.height.millimeters());
        return Volume.fromCubicMillimeters(cubicMillimeters);
    }
}