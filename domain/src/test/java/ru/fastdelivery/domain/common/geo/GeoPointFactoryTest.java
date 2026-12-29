package ru.fastdelivery.domain.common.geo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class GeoPointFactoryTest {

    final CoordinatesPropertiesProvider propertiesProvider =
            mock(CoordinatesPropertiesProvider.class);
    final GeoPointFactory factory = new GeoPointFactory(propertiesProvider);

    @Test
    @DisplayName("Latitude is not allowed -> exception")
    void whenLatitudeNotAllowed_thenException() {
        when(propertiesProvider.isLatitudeAllowed(73.398660)).thenReturn(false);
        when(propertiesProvider.isLongitudeAllowed(55.027532)).thenReturn(true);

        assertThatThrownBy(() -> factory.create(73.398660, 55.027532))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Latitude");
    }

    @Test
    @DisplayName("Longitude is not allowed -> exception")
    void whenLongitudeNotAllowed_thenException() {
        when(propertiesProvider.isLatitudeAllowed(55.0)).thenReturn(true);
        when(propertiesProvider.isLongitudeAllowed(100.0)).thenReturn(false);

        assertThatThrownBy(() -> factory.create(55.0, 100.0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Longitude");
    }

    @Test
    @DisplayName("Coordinates are allowed -> object created")
    void whenCoordinatesAllowed_thenObjectCreated() {
        when(propertiesProvider.isLatitudeAllowed(55.446008)).thenReturn(true);
        when(propertiesProvider.isLongitudeAllowed(65.339151)).thenReturn(true);

        var actual = factory.create(55.446008, 65.339151);

        assertThat(actual).isEqualTo(new GeoPoint(55.446008, 65.339151));
    }
}