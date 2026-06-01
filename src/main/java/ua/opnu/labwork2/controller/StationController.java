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
import ua.opnu.labwork2.exception.ApiErrorResponse;
import ua.opnu.labwork2.model.Scooter;
import ua.opnu.labwork2.model.Station;
import ua.opnu.labwork2.service.StationService;

import java.util.List;

@RestController
@RequestMapping("/stations")
@RequiredArgsConstructor
@Tag(
        name = "Управління станціями",
        description = "Операції для створення, перегляду, оновлення та видалення станцій паркування електросамокатів"
)
public class StationController {

    private final StationService stationService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(
            summary = "Створити станцію",
            description = "Реєструє нову станцію паркування електросамокатів у місті. Поле capacity визначає максимальну кількість самокатів на станції."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Станцію успішно створено",
                    content = @Content(schema = @Schema(implementation = Station.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Невірні вхідні дані",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
            )
    })
    public Station create(@RequestBody Station station) {
        return stationService.create(station);
    }

    @GetMapping
    @Operation(
            summary = "Отримати всі станції",
            description = "Повертає список усіх станцій паркування в системі"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Список станцій успішно отримано",
                    content = @Content(schema = @Schema(implementation = Station.class))
            )
    })
    public List<Station> getAll() {
        return stationService.getAll();
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Отримати станцію за ID",
            description = "Повертає детальну інформацію про конкретну станцію паркування"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Станцію знайдено",
                    content = @Content(schema = @Schema(implementation = Station.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Станцію з таким ID не існує",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
            )
    })
    public Station getById(@PathVariable Long id) {
        return stationService.getById(id);
    }

    @PutMapping("/{id}")
    @Operation(
            summary = "Оновити станцію",
            description = "Оновлює інформацію про станцію паркування: назву, місто, місткість"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Дані станції успішно оновлено",
                    content = @Content(schema = @Schema(implementation = Station.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Станцію з таким ID не існує",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
            )
    })
    public Station update(@PathVariable Long id, @RequestBody Station station) {
        return stationService.update(id, station);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(
            summary = "Видалити станцію",
            description = "Видаляє станцію паркування із системи за ID. Операція незворотна."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "204",
                    description = "Станцію успішно видалено"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Станцію з таким ID не існує",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
            )
    })
    public void delete(@PathVariable Long id) {
        stationService.delete(id);
    }

    @GetMapping("/{id}/scooters")
    @Operation(
            summary = "Отримати самокати станції",
            description = "Повертає список усіх електросамокатів, що знаходяться на вказаній станції"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Список самокатів станції отримано",
                    content = @Content(schema = @Schema(implementation = Scooter.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Станцію з таким ID не існує",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
            )
    })
    public List<Scooter> getScooters(@PathVariable Long id) {
        return stationService.getScootersByStation(id);
    }
}