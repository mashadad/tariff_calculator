package ru.fastdelivery.domain.delivery.shipment;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.fastdelivery.domain.common.currency.Currency;
import ru.fastdelivery.domain.common.currency.CurrencyFactory;
import ru.fastdelivery.domain.common.dimension.Length;
import ru.fastdelivery.domain.common.dimension.OuterDimensions;
import ru.fastdelivery.domain.common.geo.GeoPoint;
import ru.fastdelivery.domain.common.weight.Weight;
import ru.fastdelivery.domain.delivery.pack.Pack;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.within;

class ShipmentTest {

    final OuterDimensions dimensions = new OuterDimensions(
            Length.fromMillimeters(345),
            Length.fromMillimeters(589),
            Length.fromMillimeters(234));
    final Currency rub = new CurrencyFactory(code -> true).create("RUB");
    final GeoPoint kurgan = new GeoPoint(55.446008, 65.339151);
    final GeoPoint omsk = new GeoPoint(55.027532, 73.398660);

    @Test
    void whenSummarizingWeightOfAllPackages_thenReturnSum() {
        var weight1 = new Weight(BigInteger.TEN);
        var weight2 = new Weight(BigInteger.ONE);

        var packages = List.of(new Pack(weight1, dimensions), new Pack(weight2, dimensions));
        var shipment = new Shipment(packages, rub, kurgan, omsk);

        var massOfShipment = shipment.weightAllPackages();

        assertThat(massOfShipment.weightGrams()).isEqualByComparingTo(BigInteger.valueOf(11));
    }

    @Test
    void whenSummarizingVolumeOfAllPackages_thenReturnSum() {
        var weight = new Weight(BigInteger.TEN);

        var packages = List.of(new Pack(weight, dimensions), new Pack(weight, dimensions));
        var shipment = new Shipment(packages, rub, kurgan, omsk);

        var volumeOfShipment = shipment.volumeAllPackages();

        assertThat(volumeOfShipment.cubicMeters()).isEqualByComparingTo(new BigDecimal("0.105"));
    }

    @Test
    @DisplayName("Distance -> great-circle distance between departure and destination")
    void whenGetDistance_thenDistanceBetweenPoints() {
        var packages = List.of(new Pack(new Weight(BigInteger.TEN), dimensions));
        var shipment = new Shipment(packages, rub, kurgan, omsk);

        var actual = shipment.distance();

        assertThat(actual.kilometers())
                .isCloseTo(new BigDecimal("512.955"), within(new BigDecimal("0.01")));
    }

    @Test
    @DisplayName("Departure is not specified -> exception")
    void whenDepartureIsNull_thenException() {
        var packages = List.of(new Pack(new Weight(BigInteger.TEN), dimensions));

        assertThatThrownBy(() -> new Shipment(packages, rub, null, omsk))
                .isInstanceOf(IllegalArgumentException.class);
    }
}