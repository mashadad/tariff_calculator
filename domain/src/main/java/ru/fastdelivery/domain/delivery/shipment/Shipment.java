package ru.fastdelivery.domain.delivery.shipment;

import ru.fastdelivery.domain.common.currency.Currency;
import ru.fastdelivery.domain.common.distance.Distance;
import ru.fastdelivery.domain.common.geo.GeoPoint;
import ru.fastdelivery.domain.common.geo.GreatCircleDistance;
import ru.fastdelivery.domain.common.volume.Volume;
import ru.fastdelivery.domain.common.weight.Weight;
import ru.fastdelivery.domain.delivery.pack.Pack;

import java.util.List;

/**
 * Shipment that consists of packages.
 *
 * @param packages packages in the shipment
 * @param currency currency declared for the shipment
 * @param departure departure point
 * @param destination destination point
 */
public record Shipment(
        List<Pack> packages,
        Currency currency,
        GeoPoint departure,
        GeoPoint destination
) {
    public Shipment {
        if (departure == null || destination == null) {
            throw new IllegalArgumentException("Departure and destination must be specified!");
        }
    }

    public Weight weightAllPackages() {
        return packages.stream()
                .map(Pack::weight)
                .reduce(Weight.zero(), Weight::add);
    }

    public Volume volumeAllPackages() {
        return packages.stream()
                .map(Pack::volume)
                .reduce(Volume.zero(), Volume::add);
    }

    public Distance distance() {
        return GreatCircleDistance.between(departure, destination);
    }
}