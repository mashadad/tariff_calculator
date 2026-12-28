package ru.fastdelivery.usecase;

import lombok.RequiredArgsConstructor;
import ru.fastdelivery.domain.common.price.Price;
import ru.fastdelivery.domain.delivery.shipment.Shipment;

/**
 * Calculates the shipping price by the total weight of the packages.
 */
@RequiredArgsConstructor
public class WeightPriceCalculator {
    private final WeightPriceProvider weightPriceProvider;

    public Price calc(Shipment shipment) {
        var weightAllPackagesKg = shipment.weightAllPackages().kilograms();
        return weightPriceProvider.costPerKg().multiply(weightAllPackagesKg);
    }
}