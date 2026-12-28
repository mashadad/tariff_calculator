package ru.fastdelivery.domain.delivery.pack;

import ru.fastdelivery.domain.common.dimension.OuterDimensions;
import ru.fastdelivery.domain.common.volume.Volume;
import ru.fastdelivery.domain.common.weight.Weight;

import java.math.BigInteger;

/**
 * Cargo package.
 *
 * @param weight weight of the goods in the package
 * @param dimensions outer dimensions of the package
 */
public record Pack(Weight weight, OuterDimensions dimensions) {

    private static final Weight maxWeight = new Weight(BigInteger.valueOf(150_000));

    public Pack {
        if (weight.greaterThan(maxWeight)) {
            throw new IllegalArgumentException("Package can't be more than " + maxWeight);
        }
        if (dimensions == null) {
            throw new IllegalArgumentException("Package dimensions must be specified!");
        }
    }

    public Volume volume() {
        return dimensions.volume();
    }
}