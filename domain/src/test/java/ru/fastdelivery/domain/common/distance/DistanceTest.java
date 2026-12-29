package ru.fastdelivery.domain.common.distance;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class DistanceTest {

    @Test
    @DisplayName("Negative distance -> exception")
    void whenKilometersBelowZero_thenException() {
        var kilometers = BigDecimal.valueOf(-1);

        assertThatThrownBy(() -> new Distance(kilometers))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("Distance is null -> exception")
    void whenKilometersIsNull_thenException() {
        assertThatThrownBy(() -> new Distance(null))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("First distance is longer than second -> true")
    void whenFirstDistanceIsLonger_thenTrue() {
        var longer = new Distance(BigDecimal.valueOf(500));
        var shorter = new Distance(BigDecimal.valueOf(450));

        assertThat(longer.isLongerThan(shorter)).isTrue();
        assertThat(shorter.isLongerThan(longer)).isFalse();
        assertThat(shorter.isLongerThan(shorter)).isFalse();
    }
}