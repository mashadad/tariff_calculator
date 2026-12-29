package ru.fastdelivery.domain.common.geo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;

class GreatCircleDistanceTest {

    @ParameterizedTest(name = "({0}, {1}) -> ({2}, {3}) = {4} km")
    @CsvSource({
            "55.972642, 37.414589, 40.669578, -73.786868, 7480.668",
            "55.446008, 65.339151, 55.027532, 73.398660, 512.955",
            "55.751244, 37.618423, 59.938732, 30.316229, 634.732",
            "55.446008, 65.339151, 55.446008, 65.339151, 0",
            "0, 0, 0, 180, 20020.726"
    })
    @DisplayName("Distance between points -> correct value")
    void whenCalculateDistance_thenCorrectValue(double fromLatitude, double fromLongitude,
                                                double toLatitude, double toLongitude, double expectedKilometers) {
        var from = new GeoPoint(fromLatitude, fromLongitude);
        var to = new GeoPoint(toLatitude, toLongitude);

        var actual = GreatCircleDistance.between(from, to);

        assertThat(actual.kilometers())
                .isCloseTo(BigDecimal.valueOf(expectedKilometers),
                        within(BigDecimal.valueOf(0.01)));
    }
}