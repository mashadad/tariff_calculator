package ru.fastdelivery.domain.common.dimension;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LengthTest {

    @Test
    @DisplayName("Negative length -> exception")
    void whenMillimetersBelowZero_thenException() {
        assertThatThrownBy(() -> Length.fromMillimeters(-1))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("Length is null -> exception")
    void whenMillimetersIsNull_thenException() {
        assertThatThrownBy(() -> new Length(null))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("First length is longer than second -> true")
    void whenFirstLengthIsLonger_thenTrue() {
        var longer = Length.fromMillimeters(1501);
        var shorter = Length.fromMillimeters(1500);

        assertThat(longer.isLongerThan(shorter)).isTrue();
        assertThat(shorter.isLongerThan(longer)).isFalse();
        assertThat(shorter.isLongerThan(shorter)).isFalse();
    }

    @ParameterizedTest(name = "{0} mm -> {1} mm")
    @CsvSource({ "345, 350", "589, 600", "234, 250", "350, 350", "0, 0", "1, 50", "1499, 1500" })
    @DisplayName("Rounding up to a multiple of 50 mm -> correct value")
    void whenRoundUpToMultipleOf50_thenCorrectValue(long millimeters, long expected) {
        var actual = Length.fromMillimeters(millimeters)
                .roundUpToMultipleOf(Length.fromMillimeters(50));

        assertThat(actual).isEqualTo(Length.fromMillimeters(expected));
    }
}