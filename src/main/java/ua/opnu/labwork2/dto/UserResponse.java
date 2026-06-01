package ua.opnu.labwork2.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Відповідь із даними користувача")
public class UserResponse {

    @Schema(description = "Унікальний ідентифікатор користувача", example = "1")
    public Long id;

    @Schema(description = "Ім'я користувача", example = "Олена")
    public String firstName;

    @Schema(description = "Прізвище користувача", example = "Мельник")
    public String lastName;

    @Schema(description = "Електронна пошта користувача", example = "olena.melnyk@gmail.com")
    public String email;

    @Schema(description = "Номер телефону", example = "+380671234567")
    public String phone;
}