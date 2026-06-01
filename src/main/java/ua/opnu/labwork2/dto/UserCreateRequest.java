package ua.opnu.labwork2.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Schema(description = "Запит на створення або оновлення користувача")
public class UserCreateRequest {

    @NotBlank(message = "First name is required")
    @Schema(
            description = "Ім'я користувача",
            example = "Олена",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    public String firstName;

    @NotBlank(message = "Last name is required")
    @Schema(
            description = "Прізвище користувача",
            example = "Мельник",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    public String lastName;

    @Email(message = "Invalid email format")
    @NotBlank(message = "Email is required")
    @Schema(
            description = "Електронна пошта користувача (унікальна в системі)",
            example = "olena.melnyk@gmail.com",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    public String email;

    @Schema(
            description = "Номер телефону користувача",
            example = "+380671234567"
    )
    public String phone;
}