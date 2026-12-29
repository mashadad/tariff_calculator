package ru.fastdelivery.domain.common.geo;

import lombok.RequiredArgsConstructor;

/**
 * Creates geographic points within the allowed coordinates.
 */
@RequiredArgsConstructor
public class GeoPointFactory {

    private final CoordinatesPropertiesProvider propertiesProvider;

    /**
     * Creates a point if its latitude and longitude are within the allowed ranges.
     */
    public GeoPoint create(double latitude, double longitude) {
        if (!propertiesProvider.isLatitudeAllowed(latitude)) {
            throw new IllegalArgumentException(
                    "Latitude " + latitude + " is out of the allowed range!");
        }
        if (!propertiesProvider.isLongitudeAllowed(longitude)) {
            throw new IllegalArgumentException(
                    "Longitude " + longitude + " is out of the allowed range!");
        }
        return new GeoPoint(latitude, longitude);
    }
}