package ru.fastdelivery.presentation.api.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

import java.math.BigInteger;

/**
 * Package from the calculation request.
 *
 * @param weight package weight in grams
 * @param length package length in millimeters
 * @param width package width in millimeters
 * @param height package height in millimeters
 */
public record CargoPackage(
        @Schema(description = "Package weight, grams", example = "4564")
        @NotNull
        BigInteger weight,

        @Schema(description = "Package length, millimeters", example = "345")
        @NotNull
        BigInteger length,

        @Schema(description = "Package width, millimeters", example = "589")
        @NotNull
        BigInteger width,

        @Schema(description = "Package height, millimeters", example = "234")
        @NotNull
        BigInteger height
) {
}