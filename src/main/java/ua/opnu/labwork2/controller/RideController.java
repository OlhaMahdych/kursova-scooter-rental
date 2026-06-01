package ua.opnu.labwork2.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ua.opnu.labwork2.dto.FinishRideRequest;
import ua.opnu.labwork2.dto.StartRideRequest;
import ua.opnu.labwork2.exception.ApiErrorResponse;
import ua.opnu.labwork2.model.Ride;
import ua.opnu.labwork2.service.RideService;

import java.util.List;

@RestController
@RequestMapping("/rides")
@RequiredArgsConstructor
@Tag(
        name = "Управління поїздками",
        description = "Операції для початку, завершення та перегляду поїздок на електросамокатах"
)
public class RideController {

    private final RideService rideService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(
            summary = "Почати поїздку",
            description = "Розпочинає нову поїздку для вказаного користувача на вказаному самокаті зі вказаної станції. Самокат має бути доступним (статус AVAILABLE)."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Поїздку успішно розпочато",
                    content = @Content(schema = @Schema(implementation = Ride.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Невірні вхідні дані або самокат недоступний",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Користувача, самоката або станцію не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
            )
    })
    public Ride startRide(@RequestBody StartRideRequest request) {
        return rideService.startRide(
                request.getUserId(),
                request.getScooterId(),
                request.getStationId()
        );
    }

    @GetMapping
    @Operation(
            summary = "Отримати всі поїздки",
            description = "Повертає список усіх поїздок у системі (завершених та активних)"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Список поїздок успішно отримано",
                    content = @Content(schema = @Schema(implementation = Ride.class))
            )
    })
    public List<Ride> getAll() {
        return rideService.getAll();
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Отримати поїздку за ID",
            description = "Повертає детальну інформацію про конкретну поїздку"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Поїздку знайдено",
                    content = @Content(schema = @Schema(implementation = Ride.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Поїздку з таким ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
            )
    })
    public Ride getById(@PathVariable Long id) {
        return rideService.getById(id);
    }

    @PutMapping("/{id}/finish")
    @Operation(
            summary = "Завершити поїздку",
            description = "Завершує активну поїздку, фіксує відстань та розраховує вартість. Поїздка повинна мати статус активної."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Поїздку успішно завершено",
                    content = @Content(schema = @Schema(implementation = Ride.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Поїздка вже завершена або відстань некоректна",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Поїздку з таким ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
            )
    })
    public Ride finish(@PathVariable Long id,
                       @RequestBody FinishRideRequest request) {
        return rideService.finishRide(id, request.getDistanceKm());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(
            summary = "Видалити поїздку",
            description = "Видаляє запис про поїздку з системи за ID"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "204",
                    description = "Поїздку успішно видалено"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Поїздку з таким ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
            )
    })
    public void delete(@PathVariable Long id) {
        rideService.delete(id);
    }

    @GetMapping("/active")
    @Operation(
            summary = "Отримати активні поїздки",
            description = "Повертає список усіх поїздок, що зараз тривають (endTime = null)"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Список активних поїздок отримано",
                    content = @Content(schema = @Schema(implementation = Ride.class))
            )
    })
    public List<Ride> getActive() {
        return rideService.getActive();
    }
}