package ru.fastdelivery.usecase;

import lombok.RequiredArgsConstructor;
import ru.fastdelivery.domain.common.price.Price;
import ru.fastdelivery.domain.delivery.shipment.Shipment;

/**
 * Calculates the shipping price by the total volume of the packages.
 */
@RequiredArgsConstructor
public class VolumePriceCalculator {
    private final VolumePriceProvider volumePriceProvider;

    public Price calc(Shipment shipment) {
        var volumeAllPackages = shipment.volumeAllPackages().cubicMeters();
        return volumePriceProvider.costPerCubicMeter().multiply(volumeAllPackages);
    }
}