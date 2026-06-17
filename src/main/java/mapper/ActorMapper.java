package mapper;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

import dto.ActorDTO;
import dto.SimpleFilmDTO;
import entity.Actor;
import entity.Film;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ActorMapper {

    @Inject
    FilmMapper filmMapper;

    // Map from entity to DTO
    public ActorDTO toDTO(Actor actor) {
        if (actor == null) {
            return null;
        }
        return new ActorDTO(
                actor.actor_id,
                actor.first_name,
                actor.last_name,
                actor.films.stream().map(
                        (Film film) -> new SimpleFilmDTO(
                                film.film_id,
                                film.title))
                        .toList(),
                actor.last_update);
    }

    // Map DTO to entity
    public Actor toEntity(ActorDTO actorDTO) {
        Actor actor = new Actor();
        actor.first_name = actorDTO.first_name();
        actor.last_name = actorDTO.last_name();
        actor.last_update = LocalDateTime.now();
        actor.films = actorDTO.films().stream().map(
                (SimpleFilmDTO dto) -> (Film) Film.findById(dto.film_id())).collect(Collectors.toSet());
        return actor;
    }

    // Map from DTO to entity but update
    public void updateEntity(Actor actor, ActorDTO updatedDTO) {
        actor.first_name = updatedDTO.first_name();
        actor.last_name = updatedDTO.last_name();
        actor.last_update = LocalDateTime.now();
        actor.films = updatedDTO.films().stream().map(
                (SimpleFilmDTO dto) -> (Film)Film.findById(dto.film_id())
                ).collect(Collectors.toSet());
    }
}
