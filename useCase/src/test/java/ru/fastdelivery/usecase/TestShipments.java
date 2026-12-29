package ru.fastdelivery.usecase;

import ru.fastdelivery.domain.common.currency.Currency;
import ru.fastdelivery.domain.common.dimension.Length;
import ru.fastdelivery.domain.common.dimension.OuterDimensions;
import ru.fastdelivery.domain.common.geo.GeoPoint;
import ru.fastdelivery.domain.common.weight.Weight;
import ru.fastdelivery.domain.delivery.pack.Pack;
import ru.fastdelivery.domain.delivery.shipment.Shipment;

import java.math.BigInteger;
import java.util.List;

/**
 * Builds shipments for use case tests.
 */
final class TestShipments {

    static final GeoPoint KURGAN = new GeoPoint(55.446008, 65.339151);
    static final GeoPoint KURGAN_SUBURB = new GeoPoint(55.5, 65.4);
    static final GeoPoint OMSK = new GeoPoint(55.027532, 73.398660);

    private TestShipments() {
    }

    static Shipment shipment(Currency currency, long weightGrams, long length, long width,
                             long height) {
        return shipment(currency, weightGrams, length, width, height, KURGAN, KURGAN_SUBURB);
    }

    static Shipment shipment(Currency currency, long weightGrams, long length, long width,
                             long height, GeoPoint departure, GeoPoint destination) {
        var dimensions = new OuterDimensions(
                Length.fromMillimeters(length),
                Length.fromMillimeters(width),
                Length.fromMillimeters(height));
        var pack = new Pack(new Weight(BigInteger.valueOf(weightGrams)), dimensions);
        return new Shipment(List.of(pack), currency, departure, destination);
    }
}