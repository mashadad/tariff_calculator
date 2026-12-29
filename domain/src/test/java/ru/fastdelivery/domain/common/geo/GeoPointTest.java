package ru.fastdelivery.domain.common.geo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class GeoPointTest {

    @ParameterizedTest(name = "latitude = {0}, longitude = {1} -> exception")
    @CsvSource({ "90.1, 0", "-90.1, 0", "0, 180.1", "0, -180.1" })
    @DisplayName("Coordinates outside the Earth ranges -> exception")
    void whenCoordinatesOutOfRange_thenException(double latitude, double longitude) {
        assertThatThrownBy(() -> new GeoPoint(latitude, longitude))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("Valid coordinates -> object created")
    void whenCoordinatesValid_thenObjectCreated() {
        var actual = new GeoPoint(55.446008, 65.339151);

        assertThat(actual.latitude()).isEqualTo(55.446008);
        assertThat(actual.longitude()).isEqualTo(65.339151);
    }
}