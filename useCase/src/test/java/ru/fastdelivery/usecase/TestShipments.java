package ru.fastdelivery.usecase;

import ru.fastdelivery.domain.common.currency.Currency;
import ru.fastdelivery.domain.common.dimension.Length;
import ru.fastdelivery.domain.common.dimension.OuterDimensions;
import ru.fastdelivery.domain.common.weight.Weight;
import ru.fastdelivery.domain.delivery.pack.Pack;
import ru.fastdelivery.domain.delivery.shipment.Shipment;

import java.math.BigInteger;
import java.util.List;

/**
 * Builds shipments for use case tests.
 */
final class TestShipments {

    private TestShipments() {
    }

    static Shipment shipment(Currency currency, long weightGrams, long length, long width,
                             long height) {
        var dimensions = new OuterDimensions(
                Length.fromMillimeters(length),
                Length.fromMillimeters(width),
                Length.fromMillimeters(height));
        var pack = new Pack(new Weight(BigInteger.valueOf(weightGrams)), dimensions);
        return new Shipment(List.of(pack), currency);
    }
}