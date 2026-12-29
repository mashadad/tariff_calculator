package ru.fastdelivery.config;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.fastdelivery.domain.common.currency.CurrencyPropertiesProvider;
import ru.fastdelivery.domain.common.geo.CoordinatesPropertiesProvider;
import ru.fastdelivery.usecase.DistancePriceCalculator;
import ru.fastdelivery.usecase.VolumePriceCalculator;
import ru.fastdelivery.usecase.VolumePriceProvider;
import ru.fastdelivery.usecase.WeightPriceCalculator;
import ru.fastdelivery.usecase.WeightPriceProvider;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;

class BeansTest {

    final Beans beans = new Beans();

    @Test
    @DisplayName("Factories -> created")
    void whenCreateFactories_thenNotNull() {
        assertThat(beans.currencyFactory(mock(CurrencyPropertiesProvider.class))).isNotNull();
        assertThat(beans.geoPointFactory(mock(CoordinatesPropertiesProvider.class))).isNotNull();
    }

    @Test
    @DisplayName("Price calculators -> created")
    void whenCreateCalculators_thenNotNull() {
        assertThat(beans.weightPriceCalculator(mock(WeightPriceProvider.class))).isNotNull();
        assertThat(beans.volumePriceCalculator(mock(VolumePriceProvider.class))).isNotNull();
        assertThat(beans.distancePriceCalculator()).isNotNull();
    }

    @Test
    @DisplayName("Tariff calculation use case -> created")
    void whenCreateUseCase_thenNotNull() {
        var useCase = beans.tariffCalculateUseCase(
                mock(WeightPriceCalculator.class),
                mock(VolumePriceCalculator.class),
                mock(DistancePriceCalculator.class),
                mock(WeightPriceProvider.class));

        assertThat(useCase).isNotNull();
    }
}