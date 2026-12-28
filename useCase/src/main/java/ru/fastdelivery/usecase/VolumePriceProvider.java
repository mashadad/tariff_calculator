package ru.fastdelivery.usecase;

import ru.fastdelivery.domain.common.price.Price;

/**
 * Shipping rate for the cargo volume.
 */
public interface VolumePriceProvider {
    Price costPerCubicMeter();
}