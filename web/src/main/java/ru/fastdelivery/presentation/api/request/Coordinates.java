package ru.fastdelivery.presentation.api.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

/**
 * Coordinates of a point from the calculation request.
 *
 * @param latitude latitude in degrees
 * @param longitude longitude in degrees
 */
public record Coordinates(
        @Schema(description = "Latitude, degrees", example = "55.446008")
        @NotNull
        Double latitude,

        @Schema(description = "Longitude, degrees", example = "65.339151")
        @NotNull
        Double longitude
) {
}