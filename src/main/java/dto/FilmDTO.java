package dto;

import java.time.Year;
import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record FilmDTO(
        Long film_id,
        @NotBlank(message = "Field cannot be blank!") String title,
        List<SimpleActorDTO> actors,
        @NotBlank(message = "Field cannot be blank!") String description,
        @NotNull(message = "Field cannot be blank!") Year release_year,
        @NotNull(message = "Field cannot be blank!") Long language_id
) {
}
