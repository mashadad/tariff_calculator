package ru.fastdelivery.properties_provider;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import ru.fastdelivery.properties.provider.CoordinatesProperties;

import static org.assertj.core.api.Assertions.assertThat;

class CoordinatesPropertiesTest {

    CoordinatesProperties properties;

    @BeforeEach
    void init() {
        properties = new CoordinatesProperties();
        properties.setLatitude(range(45, 65));
        properties.setLongitude(range(30, 96));
    }

    @ParameterizedTest(name = "latitude = {0} -> {1}")
    @CsvSource({ "44.99, false", "45, true", "55.4, true", "65, true", "65.01, false" })
    @DisplayName("Latitude within configured range -> allowed")
    void whenCheckLatitude_thenCompareWithRange(double latitude, boolean expected) {
        assertThat(properties.isLatitudeAllowed(latitude)).isEqualTo(expected);
    }

    @ParameterizedTest(name = "longitude = {0} -> {1}")
    @CsvSource({ "29.99, false", "30, true", "73.4, true", "96, true", "96.01, false" })
    @DisplayName("Longitude within configured range -> allowed")
    void whenCheckLongitude_thenCompareWithRange(double longitude, boolean expected) {
        assertThat(properties.isLongitudeAllowed(longitude)).isEqualTo(expected);
    }

    private static CoordinatesProperties.Range range(double min, double max) {
        var range = new CoordinatesProperties.Range();
        range.setMin(min);
        range.setMax(max);
        return range;
    }
}