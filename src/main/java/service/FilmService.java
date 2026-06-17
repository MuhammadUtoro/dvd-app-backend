package service;

import java.util.List;

import dto.FilmDTO;
import entity.Actor;
import entity.Film;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import jakarta.ws.rs.NotFoundException;
import mapper.FilmMapper;

@ApplicationScoped
public class FilmService {
    @Inject
    FilmMapper filmMapper;

    // getAllFilmsDTO
    public List<FilmDTO> getAllFilmsDTO() {
        List<Film> films = Film.listAll();
        return films.stream()
                .map(filmMapper::toDTO)
                .toList();
    }

    // getFilmById
    public FilmDTO getFilmById(Long film_id) {
        Film film = Film.findById(film_id);
        if (film == null) {
            throw new NotFoundException("Film not found!");
        }
        return filmMapper.toDTO(film);
    }

    // addNewFilm
    @Transactional
    public FilmDTO addNewFilm(@Valid FilmDTO filmDTO) {
        Film film = filmMapper.toEntity(filmDTO);
        film.persist();
        return filmMapper.toDTO(film);
    }

    // updateFilm
    @Transactional
    public FilmDTO updateFilm(long film_id, @Valid FilmDTO updatedFilmDTO) {
        Film film = Film.findById(film_id);
        if (film == null) {
            throw new NotFoundException("Film not found!");
        }
        filmMapper.updateEntity(film, updatedFilmDTO);
        return filmMapper.toDTO(film);
    }

    // deleteFilm
    @Transactional
    public void deleteFilm(long film_id) {
        Film film = Film.findById(film_id);
        if (film == null) {
            throw new NotFoundException("Film not found!");
        }
        film.delete();
    }

    // AssignFilmToActor
    @Transactional
    public FilmDTO assignFilmToActor(Long film_id, Long actor_id) {
        Film film = Film.findById(film_id);
        if (film == null) {
            throw new NotFoundException("Film not found!");
        }
        Actor actor = Actor.findById(actor_id);
        if (actor == null) {
            throw new NotFoundException("Actor is not found!");
        }

        actor.films.add(film);
        film.actors.add(actor);

        return filmMapper.toDTO(film);
    }
}
