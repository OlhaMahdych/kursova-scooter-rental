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
import ua.opnu.labwork2.service.ScooterService;

import java.util.List;

@RestController
@RequestMapping("/scooters")
@RequiredArgsConstructor
@Tag(
        name = "Управління самокатами",
        description = "Операції для додавання, перегляду, оновлення та видалення електросамокатів, а також управління їх категоріями"
)
public class ScooterController {

    private final ScooterService scooterService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(
            summary = "Додати самокат",
            description = "Реєструє новий електросамокат у системі. Статус самоката за замовчуванням — AVAILABLE."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Самокат успішно додано",
                    content = @Content(schema = @Schema(implementation = Scooter.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Невірні вхідні дані",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
            )
    })
    public Scooter create(@RequestBody Scooter scooter) {
        return scooterService.create(scooter);
    }

    @GetMapping
    @Operation(
            summary = "Отримати всі самокати",
            description = "Повертає список усіх електросамокатів у системі незалежно від їх статусу"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Список самокатів успішно отримано",
                    content = @Content(schema = @Schema(implementation = Scooter.class))
            )
    })
    public List<Scooter> getAll() {
        return scooterService.getAll();
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Отримати самокат за ID",
            description = "Повертає детальну інформацію про конкретний електросамокат"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Самокат знайдено",
                    content = @Content(schema = @Schema(implementation = Scooter.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Самокат з таким ID не існує",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
            )
    })
    public Scooter getById(@PathVariable Long id) {
        return scooterService.getById(id);
    }

    @PutMapping("/{id}")
    @Operation(
            summary = "Оновити самокат",
            description = "Оновлює дані електросамоката: модель, статус, рівень заряду батареї"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Дані самоката успішно оновлено",
                    content = @Content(schema = @Schema(implementation = Scooter.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Самокат з таким ID не існує",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
            )
    })
    public Scooter update(@PathVariable Long id, @RequestBody Scooter scooter) {
        return scooterService.update(id, scooter);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(
            summary = "Видалити самокат",
            description = "Видаляє електросамокат із системи за ID. Операція незворотна."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "204",
                    description = "Самокат успішно видалено"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Самокат з таким ID не існує",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
            )
    })
    public void delete(@PathVariable Long id) {
        scooterService.delete(id);
    }

    @GetMapping("/station/{stationId}")
    @Operation(
            summary = "Отримати самокати станції",
            description = "Повертає всі електросамокати, що прикріплені до вказаної станції паркування"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Список самокатів станції отримано",
                    content = @Content(schema = @Schema(implementation = Scooter.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Станцію з таким ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
            )
    })
    public List<Scooter> getByStation(@PathVariable Long stationId) {
        return scooterService.getByStation(stationId);
    }

    @PostMapping("/{id}/categories/{categoryId}")
    @Operation(
            summary = "Додати категорію до самоката",
            description = "Прив'язує технічну категорію до електросамоката. Один самокат може належати до кількох категорій."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Категорію успішно додано до самоката",
                    content = @Content(schema = @Schema(implementation = Scooter.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Самокат або категорію не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "Самокат вже має цю категорію",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
            )
    })
    public Scooter addCategory(@PathVariable Long id, @PathVariable Long categoryId) {
        return scooterService.addCategory(id, categoryId);
    }

    @DeleteMapping("/{id}/categories/{categoryId}")
    @Operation(
            summary = "Видалити категорію у самоката",
            description = "Від'єднує технічну категорію від електросамоката"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Категорію успішно видалено у самоката",
                    content = @Content(schema = @Schema(implementation = Scooter.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Самокат або категорію не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
            )
    })
    public Scooter removeCategory(@PathVariable Long id, @PathVariable Long categoryId) {
        return scooterService.removeCategory(id, categoryId);
    }
}