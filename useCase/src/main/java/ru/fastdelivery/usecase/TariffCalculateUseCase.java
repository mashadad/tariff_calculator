package ru.fastdelivery.usecase;

import lombok.RequiredArgsConstructor;
import ru.fastdelivery.domain.common.price.Price;
import ru.fastdelivery.domain.delivery.shipment.Shipment;

import javax.inject.Named;

/**
 * Calculates the shipping price of a shipment.
 */
@Named
@RequiredArgsConstructor
public class TariffCalculateUseCase {
    private final WeightPriceCalculator weightPriceCalculator;
    private final VolumePriceCalculator volumePriceCalculator;
    private final DistancePriceCalculator distancePriceCalculator;
    private final WeightPriceProvider weightPriceProvider;

    /**
     * Takes the higher of the prices by weight and by volume, but not less than the minimal
     * price, as the base price and applies the distance to it.
     */
    public Price calc(Shipment shipment) {
        var weightPrice = weightPriceCalculator.calc(shipment);
        var volumePrice = volumePriceCalculator.calc(shipment);
        var basePrice = weightPrice
                .max(volumePrice)
                .max(minimalPrice());

        return distancePriceCalculator.calc(basePrice, shipment.distance());
    }

    public Price minimalPrice() {
        return weightPriceProvider.minimalPrice();
    }
}