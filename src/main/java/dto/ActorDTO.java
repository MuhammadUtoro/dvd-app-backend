package dto;

import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;
import java.util.List;

public record ActorDTO(
    Long actor_id,

    @NotBlank(message = "Field cannot be blank!") String first_name,

    @NotBlank(message = "Field cannot be blank!") String last_name,
    List<SimpleFilmDTO> films,
    LocalDateTime last_update
) {}
