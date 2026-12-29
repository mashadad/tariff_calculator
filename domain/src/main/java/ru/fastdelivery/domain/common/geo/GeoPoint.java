package ru.fastdelivery.domain.common.geo;

/**
 * Geographic point.
 *
 * @param latitude latitude in degrees
 * @param longitude longitude in degrees
 */
public record GeoPoint(double latitude, double longitude) {

    private static final double MAX_LATITUDE = 90;
    private static final double MAX_LONGITUDE = 180;

    public GeoPoint {
        if (Math.abs(latitude) > MAX_LATITUDE) {
            throw new IllegalArgumentException("Latitude must be between -90 and 90!");
        }
        if (Math.abs(longitude) > MAX_LONGITUDE) {
            throw new IllegalArgumentException("Longitude must be between -180 and 180!");
        }
    }
}