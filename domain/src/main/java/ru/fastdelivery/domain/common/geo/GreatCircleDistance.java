package ru.fastdelivery.domain.common.geo;

import ru.fastdelivery.domain.common.distance.Distance;

import java.math.BigDecimal;

/**
 * Great-circle distance calculated with the haversine formula modified for antipodes.
 */
public final class GreatCircleDistance {

    private static final double EARTH_RADIUS_KM = 6372.795;

    private GreatCircleDistance() {
    }

    /**
     * Calculates the shortest distance between two points on the Earth surface.
     */
    public static Distance between(GeoPoint from, GeoPoint to) {
        double fromLatitude = Math.toRadians(from.latitude());
        double toLatitude = Math.toRadians(to.latitude());
        double deltaLongitude = Math.toRadians(to.longitude() - from.longitude());

        double y = Math.hypot(
                Math.cos(toLatitude) * Math.sin(deltaLongitude),
                Math.cos(fromLatitude) * Math.sin(toLatitude)
                        - Math.sin(fromLatitude) * Math.cos(toLatitude) * Math.cos(deltaLongitude));
        double x = Math.sin(fromLatitude) * Math.sin(toLatitude)
                + Math.cos(fromLatitude) * Math.cos(toLatitude) * Math.cos(deltaLongitude);

        double angularDistance = Math.atan2(y, x);
        return new Distance(BigDecimal.valueOf(angularDistance * EARTH_RADIUS_KM));
    }
}