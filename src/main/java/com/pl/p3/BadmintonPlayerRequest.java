package com.pl.p3;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * Request payload for creating or updating a badminton player.
 */
public record BadmintonPlayerRequest(
        @NotNull @Min(1) Integer rank,
        @NotNull @Min(0) Integer points,
        @NotNull @Min(0) Integer tournaments,
        @NotBlank String name,
        @NotBlank String nationality
) {
}
