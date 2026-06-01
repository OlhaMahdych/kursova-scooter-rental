package ua.opnu.labwork2.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ua.opnu.labwork2.dto.UserCreateRequest;
import ua.opnu.labwork2.dto.UserResponse;
import ua.opnu.labwork2.exception.ApiErrorResponse;
import ua.opnu.labwork2.model.Ride;
import ua.opnu.labwork2.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
@Tag(
        name = "Управління користувачами",
        description = "Операції для реєстрації, перегляду, оновлення та видалення користувачів системи оренди"
)
public class UserController {

    private final UserService userService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(
            summary = "Створити користувача",
            description = "Реєструє нового користувача в системі. Email має бути унікальним. Поля firstName, lastName та email є обов'язковими."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Користувача успішно створено",
                    content = @Content(schema = @Schema(implementation = UserResponse.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Помилка валідації: обов'язкові поля відсутні або email невірного формату",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
            )
    })
    public UserResponse create(@Valid @RequestBody UserCreateRequest request) {
        return userService.toResponse(userService.createFromDto(request));
    }

    @GetMapping
    @Operation(
            summary = "Отримати всіх користувачів",
            description = "Повертає список усіх зареєстрованих користувачів системи"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Список користувачів успішно отримано",
                    content = @Content(schema = @Schema(implementation = UserResponse.class))
            )
    })
    public List<UserResponse> getAll() {
        return userService.getAll()
                .stream()
                .map(userService::toResponse)
                .toList();
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Отримати користувача за ID",
            description = "Повертає дані одного користувача за його унікальним ідентифікатором"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Користувача знайдено",
                    content = @Content(schema = @Schema(implementation = UserResponse.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Користувача з таким ID не існує",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
            )
    })
    public UserResponse getById(@PathVariable Long id) {
        return userService.toResponse(userService.getById(id));
    }

    @PutMapping("/{id}")
    @Operation(
            summary = "Оновити дані користувача",
            description = "Оновлює інформацію про існуючого користувача. Усі поля замінюються новими значеннями."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Дані користувача успішно оновлено",
                    content = @Content(schema = @Schema(implementation = UserResponse.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Користувача з таким ID не існує",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
            )
    })
    public UserResponse update(@PathVariable Long id,
                               @RequestBody UserCreateRequest request) {
        return userService.toResponse(
                userService.update(id, userService.createFromDto(request))
        );
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(
            summary = "Видалити користувача",
            description = "Видаляє користувача з системи за ID. Операція незворотна."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "204",
                    description = "Користувача успішно видалено"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Користувача з таким ID не існує",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
            )
    })
    public void delete(@PathVariable Long id) {
        userService.delete(id);
    }

    @GetMapping("/{id}/rides")
    @Operation(
            summary = "Отримати поїздки користувача",
            description = "Повертає повну історію поїздок конкретного користувача"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Список поїздок успішно отримано"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Користувача з таким ID не існує",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
            )
    })
    public List<Ride> getRides(@PathVariable Long id) {
        return userService.getRidesByUser(id);
    }
}