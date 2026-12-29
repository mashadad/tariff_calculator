package ru.fastdelivery.properties.provider;

import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import ru.fastdelivery.domain.common.geo.CoordinatesPropertiesProvider;

/**
 * Allowed coordinates ranges from the configuration.
 */
@ConfigurationProperties("coordinates")
@Setter
public class CoordinatesProperties implements CoordinatesPropertiesProvider {

    private Range latitude;
    private Range longitude;

    @Override
    public boolean isLatitudeAllowed(double value) {
        return latitude.contains(value);
    }

    @Override
    public boolean isLongitudeAllowed(double value) {
        return longitude.contains(value);
    }

    /**
     * Range of allowed values, both bounds included.
     */
    @Setter
    public static class Range {
        private double min;
        private double max;

        boolean contains(double value) {
            return value >= min && value <= max;
        }
    }
}