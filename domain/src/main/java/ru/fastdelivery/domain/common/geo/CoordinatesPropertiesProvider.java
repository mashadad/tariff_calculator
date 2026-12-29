package ru.fastdelivery.domain.common.geo;

/**
 * Allowed coordinates of departure and destination points.
 */
public interface CoordinatesPropertiesProvider {

    boolean isLatitudeAllowed(double latitude);

    boolean isLongitudeAllowed(double longitude);
}