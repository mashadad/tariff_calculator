package ru.fastdelivery.domain.delivery.pack;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.fastdelivery.domain.common.dimension.Length;
import ru.fastdelivery.domain.common.dimension.OuterDimensions;
import ru.fastdelivery.domain.common.weight.Weight;

import java.math.BigDecimal;
import java.math.BigInteger;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class PackTest {

    final OuterDimensions dimensions = new OuterDimensions(
            Length.fromMillimeters(345),
            Length.fromMillimeters(589),
            Length.fromMillimeters(234));

    @Test
    void whenWeightMoreThanMaxWeight_thenThrowException() {
        var weight = new Weight(BigInteger.valueOf(150_001));
        assertThatThrownBy(() -> new Pack(weight, dimensions))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void whenWeightLessThanMaxWeight_thenObjectCreated() {
        var actual = new Pack(new Weight(BigInteger.valueOf(1_000)), dimensions);
        assertThat(actual.weight()).isEqualTo(new Weight(BigInteger.valueOf(1_000)));
    }

    @Test
    @DisplayName("Dimensions are not specified -> exception")
    void whenDimensionsIsNull_thenThrowException() {
        var weight = new Weight(BigInteger.valueOf(1_000));
        assertThatThrownBy(() -> new Pack(weight, null))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("Package volume -> volume of its dimensions")
    void whenGetVolume_thenVolumeOfDimensions() {
        var pack = new Pack(new Weight(BigInteger.valueOf(1_000)), dimensions);

        assertThat(pack.volume().cubicMeters()).isEqualByComparingTo(new BigDecimal("0.0525"));
    }
}