package ru.fastdelivery.calc;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import ru.fastdelivery.ControllerTest;
import ru.fastdelivery.domain.common.currency.CurrencyFactory;
import ru.fastdelivery.domain.common.geo.GeoPoint;
import ru.fastdelivery.domain.common.geo.GeoPointFactory;
import ru.fastdelivery.domain.common.price.Price;
import ru.fastdelivery.presentation.api.request.CalculatePackagesRequest;
import ru.fastdelivery.presentation.api.request.CargoPackage;
import ru.fastdelivery.presentation.api.request.Coordinates;
import ru.fastdelivery.presentation.api.response.CalculatePackagesResponse;
import ru.fastdelivery.usecase.TariffCalculateUseCase;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyDouble;
import static org.mockito.Mockito.when;

class CalculateControllerTest extends ControllerTest {

    final String baseCalculateApi = "/api/v1/calculate/";
    final Coordinates departure = new Coordinates(55.446008, 65.339151);
    final Coordinates destination = new Coordinates(55.027532, 73.398660);
    @MockBean
    TariffCalculateUseCase useCase;
    @MockBean
    CurrencyFactory currencyFactory;
    @MockBean
    GeoPointFactory geoPointFactory;

    @BeforeEach
    void init() {
        when(geoPointFactory.create(anyDouble(), anyDouble()))
                .thenReturn(new GeoPoint(55.446008, 65.339151));
    }

    @Test
    @DisplayName("Valid calculation data -> response 200")
    void whenValidInputData_thenReturn200() {
        var request = request(List.of(cargoPackage(345, 589, 234)));
        var rub = new CurrencyFactory(code -> true).create("RUB");
        when(useCase.calc(any())).thenReturn(new Price(BigDecimal.valueOf(10), rub));
        when(useCase.minimalPrice()).thenReturn(new Price(BigDecimal.valueOf(5), rub));

        ResponseEntity<CalculatePackagesResponse> response =
                restTemplate.postForEntity(baseCalculateApi, request, CalculatePackagesResponse.class);

        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    @DisplayName("Packages list is null -> response 400")
    void whenEmptyListPackages_thenReturn400() {
        var request = request(null);

        ResponseEntity<String> response =
                restTemplate.postForEntity(baseCalculateApi, request, String.class);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
    }

    @ParameterizedTest(name = "length = {0}, width = {1}, height = {2} -> response 400")
    @CsvSource({
            "-1, 589, 234", "345, -1, 234", "345, 589, -1",
            "1501, 589, 234", "345, 1501, 234", "345, 589, 1501"
    })
    @DisplayName("Dimension below 0 or above 1500 mm -> response 400")
    void whenDimensionOutOfRange_thenReturn400(long length, long width, long height) {
        var request = request(List.of(cargoPackage(length, width, height)));

        ResponseEntity<String> response =
                restTemplate.postForEntity(baseCalculateApi, request, String.class);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
    }

    @Test
    @DisplayName("Dimension is not specified -> response 400")
    void whenDimensionIsNull_thenReturn400() {
        var cargoPackage = new CargoPackage(BigInteger.TEN, null, BigInteger.TEN, BigInteger.TEN);
        var request = request(List.of(cargoPackage));

        ResponseEntity<String> response =
                restTemplate.postForEntity(baseCalculateApi, request, String.class);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
    }

    @Test
    @DisplayName("Coordinates are out of the allowed range -> response 400")
    void whenCoordinatesNotAllowed_thenReturn400() {
        when(geoPointFactory.create(anyDouble(), anyDouble()))
                .thenThrow(new IllegalArgumentException("Latitude is out of the allowed range!"));
        var request = request(List.of(cargoPackage(345, 589, 234)));

        ResponseEntity<String> response =
                restTemplate.postForEntity(baseCalculateApi, request, String.class);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
    }

    @Test
    @DisplayName("Departure latitude is not specified -> response 400")
    void whenLatitudeIsNull_thenReturn400() {
        var request = new CalculatePackagesRequest(List.of(cargoPackage(345, 589, 234)), "RUB",
                destination, new Coordinates(null, 65.339151));

        ResponseEntity<String> response =
                restTemplate.postForEntity(baseCalculateApi, request, String.class);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
    }

    private CalculatePackagesRequest request(List<CargoPackage> packages) {
        return new CalculatePackagesRequest(packages, "RUB", destination, departure);
    }

    private static CargoPackage cargoPackage(long length, long width, long height) {
        return new CargoPackage(
                BigInteger.valueOf(4564),
                BigInteger.valueOf(length),
                BigInteger.valueOf(width),
                BigInteger.valueOf(height));
    }

    @Test
    @DisplayName("Validation error -> response in the ApiError format")
    void whenValidationFails_thenReturnApiError() {
        var request = request(null);

        ResponseEntity<String> response =
                restTemplate.postForEntity(baseCalculateApi, request, String.class);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertThat(response.getBody())
                .contains("\"status\":\"error\"")
                .contains("packages");
    }
}