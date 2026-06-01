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
import ua.opnu.labwork2.model.ScooterCategory;
import ua.opnu.labwork2.service.ScooterCategoryService;

import java.util.List;

@RestController
@RequestMapping("/scooter-categories")
@RequiredArgsConstructor
@Tag(
        name = "Управління категоріями самокатів",
        description = "Операції для створення та управління технічними категоріями електросамокатів (стандартний, потужний, з великим акумулятором тощо)"
)
public class ScooterCategoryController {

    private final ScooterCategoryService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(
            summary = "Створити категорію",
            description = "Створює нову технічну категорію для класифікації електросамокатів. Назва категорії має бути унікальною."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Категорію успішно створено",
                    content = @Content(schema = @Schema(implementation = ScooterCategory.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Невірні вхідні дані або категорія з такою назвою вже існує",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
            )
    })
    public ScooterCategory create(@RequestBody ScooterCategory category) {
        return service.create(category);
    }

    @GetMapping
    @Operation(
            summary = "Отримати всі категорії",
            description = "Повертає список усіх технічних категорій електросамокатів"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Список категорій успішно отримано",
                    content = @Content(schema = @Schema(implementation = ScooterCategory.class))
            )
    })
    public List<ScooterCategory> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Отримати категорію за ID",
            description = "Повертає детальну інформацію про конкретну технічну категорію самокатів"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Категорію знайдено",
                    content = @Content(schema = @Schema(implementation = ScooterCategory.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Категорію з таким ID не існує",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
            )
    })
    public ScooterCategory getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(
            summary = "Видалити категорію",
            description = "Видаляє технічну категорію із системи за ID. Перед видаленням переконайтесь, що жоден самокат не використовує цю категорію."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "204",
                    description = "Категорію успішно видалено"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Категорію з таким ID не існує",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
            )
    })
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}