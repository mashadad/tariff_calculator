package ru.fastdelivery.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import ru.fastdelivery.domain.common.currency.CurrencyFactory;
import ru.fastdelivery.domain.common.currency.CurrencyPropertiesProvider;
import ru.fastdelivery.domain.common.geo.CoordinatesPropertiesProvider;
import ru.fastdelivery.domain.common.geo.GeoPointFactory;
import ru.fastdelivery.usecase.DistancePriceCalculator;
import ru.fastdelivery.usecase.TariffCalculateUseCase;
import ru.fastdelivery.usecase.VolumePriceCalculator;
import ru.fastdelivery.usecase.VolumePriceProvider;
import ru.fastdelivery.usecase.WeightPriceCalculator;
import ru.fastdelivery.usecase.WeightPriceProvider;

/**
 * Bean definitions for all application modules.
 */
@Configuration
public class Beans {

    @Bean
    public CurrencyFactory currencyFactory(CurrencyPropertiesProvider currencyProperties) {
        return new CurrencyFactory(currencyProperties);
    }

    @Bean
    public GeoPointFactory geoPointFactory(CoordinatesPropertiesProvider coordinatesProperties) {
        return new GeoPointFactory(coordinatesProperties);
    }

    @Bean
    public WeightPriceCalculator weightPriceCalculator(WeightPriceProvider weightPriceProvider) {
        return new WeightPriceCalculator(weightPriceProvider);
    }

    @Bean
    public VolumePriceCalculator volumePriceCalculator(VolumePriceProvider volumePriceProvider) {
        return new VolumePriceCalculator(volumePriceProvider);
    }

    @Bean
    public DistancePriceCalculator distancePriceCalculator() {
        return new DistancePriceCalculator();
    }

    @Bean
    public TariffCalculateUseCase tariffCalculateUseCase(
            WeightPriceCalculator weightPriceCalculator,
            VolumePriceCalculator volumePriceCalculator,
            DistancePriceCalculator distancePriceCalculator,
            WeightPriceProvider weightPriceProvider) {
        return new TariffCalculateUseCase(weightPriceCalculator, volumePriceCalculator,
                distancePriceCalculator, weightPriceProvider);
    }
}