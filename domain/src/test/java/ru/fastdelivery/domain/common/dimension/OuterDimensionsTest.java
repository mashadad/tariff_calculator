package ru.fastdelivery.domain.common.dimension;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class OuterDimensionsTest {

    @ParameterizedTest(name = "length = {0}, width = {1}, height = {2} -> exception")
    @CsvSource({ "1501, 100, 100", "100, 1501, 100", "100, 100, 1501" })
    @DisplayName("One of the dimensions is longer than 1500 mm -> exception")
    void whenDimensionLongerThanMax_thenException(long length, long width, long height) {
        assertThatThrownBy(() -> dimensions(length, width, height))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("Dimension is not specified -> exception")
    void whenDimensionIsNull_thenException() {
        var length = Length.fromMillimeters(100);

        assertThatThrownBy(() -> new OuterDimensions(length, length, null))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("All dimensions are 1500 mm -> object created")
    void whenDimensionsEqualToMax_thenObjectCreated() {
        var actual = dimensions(1500, 1500, 1500);

        assertThat(actual.length()).isEqualTo(Length.fromMillimeters(1500));
    }

    @Test
    @DisplayName("Normalization -> dimensions rounded up to a multiple of 50 mm")
    void whenNormalized_thenRoundedUpToMultipleOf50() {
        var actual = dimensions(345, 589, 234).normalized();

        assertThat(actual).isEqualTo(dimensions(350, 600, 250));
    }

    @Test
    @DisplayName("Volume -> calculated from the normalized dimensions")
    void whenCalculateVolume_thenUseNormalizedDimensions() {
        var actual = dimensions(345, 589, 234).volume();

        assertThat(actual.cubicMeters()).isEqualByComparingTo(new BigDecimal("0.0525"));
    }

    private static OuterDimensions dimensions(long length, long width, long height) {
        return new OuterDimensions(
                Length.fromMillimeters(length),
                Length.fromMillimeters(width),
                Length.fromMillimeters(height));
    }
}