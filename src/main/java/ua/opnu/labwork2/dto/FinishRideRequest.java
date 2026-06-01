package ua.opnu.labwork2.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@Schema(description = "Запит на завершення поїздки")
public class FinishRideRequest {

    @NotNull(message = "Distance is required")
    @Positive(message = "Distance must be positive")
    @Schema(
            description = "Пройдена відстань у кілометрах",
            example = "3.7",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Double distanceKm;

    public Double getDistanceKm() { return distanceKm; }
}