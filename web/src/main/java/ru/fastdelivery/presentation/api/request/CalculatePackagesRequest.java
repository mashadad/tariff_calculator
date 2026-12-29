package ru.fastdelivery.presentation.api.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

/**
 * Request for the shipping price calculation.
 *
 * @param packages packages of the shipment
 * @param currencyCode three-letter currency code
 * @param destination coordinates of the destination point
 * @param departure coordinates of the departure point
 */
@Schema(description = "Shipping price calculation data")
public record CalculatePackagesRequest(
        @Schema(description = "Shipment packages",
                example = "[{\"weight\": 4564, \"length\": 345, \"width\": 589, \"height\": 234}]")
        @NotNull
        @NotEmpty
        @Valid
        List<CargoPackage> packages,

        @Schema(description = "Three-letter currency code", example = "RUB")
        @NotNull
        String currencyCode,

        @Schema(description = "Destination point")
        @NotNull
        @Valid
        Coordinates destination,

        @Schema(description = "Departure point")
        @NotNull
        @Valid
        Coordinates departure
) {
}