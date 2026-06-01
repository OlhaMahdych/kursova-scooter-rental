package ua.opnu.labwork2.exception;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Структура відповіді сервера у разі помилки")
public class ApiErrorResponse {

    @Schema(
            description = "Карта помилок: ключ — назва поля або 'error', значення — опис помилки",
            example = "{\"email\": \"Невірний формат email\", \"firstName\": \"Поле не може бути порожнім\"}"
    )
    private Map<String, String> errors;
}