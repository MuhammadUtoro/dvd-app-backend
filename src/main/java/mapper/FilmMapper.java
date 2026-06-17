package mapper;

import java.util.stream.Collectors;

import dto.FilmDTO;
import dto.SimpleActorDTO;
import entity.Actor;
import entity.Film;
import entity.Language;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class FilmMapper {
    // toDTO
    public FilmDTO toDTO(Film film) {
        if (film == null) {
            return null;
        }
        return new FilmDTO(
                film.film_id,
                film.title,
                film.actors.stream()
                        .map((Actor actor) -> new SimpleActorDTO(
                                actor.actor_id,
                                actor.first_name,
                                actor.last_name))
                        .toList(),
                film.description,
                film.release_year,
                film.language.language_id);
    }

    // toEntity
    public Film toEntity(FilmDTO filmDTO) {
        Film film = new Film();
        film.title = filmDTO.title();
        film.description = filmDTO.description();
        film.release_year = filmDTO.release_year();
        film.language = Language.findById(filmDTO.language_id());
        film.actors = filmDTO.actors().stream().map(
                (SimpleActorDTO dto) -> (Actor)Actor.findById(dto.actor_id())).collect(Collectors.toSet());
        return film;
    }

    // UpdatedEntity
    public void updateEntity(Film film, FilmDTO updatedFilmDTO) {
        film.title = updatedFilmDTO.title();
        film.description = updatedFilmDTO.description();
        film.release_year = updatedFilmDTO.release_year();
        film.language = Language.findById(updatedFilmDTO.language_id());
        film.actors = updatedFilmDTO.actors().stream().map(
                (SimpleActorDTO dto) -> (Actor)Actor.findById(dto.actor_id())
                ).collect(Collectors.toSet());
    }
}
