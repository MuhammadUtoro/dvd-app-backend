package dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UserRegistrationDTO(
        @NotBlank(message="username cannot be blank!")
        String username,
        @Email
        String user_email,
        @NotBlank
        String password
        ){

        }
