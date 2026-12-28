package ru.fastdelivery.domain.common.volume;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.math.BigDecimal;
import java.math.BigInteger;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class VolumeTest {

    @Test
    @DisplayName("Negative volume -> exception")
    void whenCubicMetersBelowZero_thenException() {
        var cubicMeters = new BigDecimal("-0.0001");

        assertThatThrownBy(() -> new Volume(cubicMeters))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("Volume is null -> exception")
    void whenCubicMetersIsNull_thenException() {
        assertThatThrownBy(() -> new Volume(null))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest(name = "{0} mm3 -> {1} m3")
    @CsvSource({ "52500000, 0.0525", "125000, 0.0001", "0, 0", "3375000000, 3.375" })
    @DisplayName("Conversion from cubic millimeters -> four decimal places")
    void whenFromCubicMillimeters_thenRoundedToFourDecimalPlaces(
            BigInteger cubicMillimeters, BigDecimal expected) {
        var actual = Volume.fromCubicMillimeters(cubicMillimeters);

        assertThat(actual.cubicMeters()).isEqualByComparingTo(expected);
    }

    @Test
    @DisplayName("Adding volume -> volume increased")
    void whenAddVolume_thenVolumeIncreased() {
        var actual = new Volume(new BigDecimal("0.0525")).add(new Volume(new BigDecimal("0.1")));

        assertThat(actual.cubicMeters()).isEqualByComparingTo(new BigDecimal("0.1525"));
    }
}