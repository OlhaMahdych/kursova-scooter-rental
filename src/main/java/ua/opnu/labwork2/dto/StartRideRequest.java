package ua.opnu.labwork2.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

@Schema(description = "Запит на початок нової поїздки")
public class StartRideRequest {

    @NotNull(message = "User ID is required")
    @Schema(
            description = "Ідентифікатор користувача, який починає поїздку",
            example = "1",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Long userId;

    @NotNull(message = "Scooter ID is required")
    @Schema(
            description = "Ідентифікатор самоката",
            example = "5",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Long scooterId;

    @NotNull(message = "Station ID is required")
    @Schema(
            description = "Ідентифікатор станції, з якої починається поїздка",
            example = "2",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Long stationId;

    public Long getUserId() { return userId; }
    public Long getScooterId() { return scooterId; }
    public Long getStationId() { return stationId; }
}