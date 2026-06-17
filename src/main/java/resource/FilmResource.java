package resource;

import java.util.List;

import dto.FilmDTO;
import io.quarkus.security.Authenticated;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.PATCH;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import service.FilmService;

@Path("/films")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Authenticated
public class FilmResource {
    @Inject
    FilmService filmService;

    @GET
    @Path("/public/lists")
    public Response getAllFilmsDTO() {
        List<FilmDTO> filmDTOs = filmService.getAllFilmsDTO();
        return Response.status(Response.Status.OK).entity(filmDTOs).build();
    }

    @GET
    @Path("/public/{film_id}")
    public Response getFilmById(@PathParam("film_id") Long film_id) {
        FilmDTO filmDTO = filmService.getFilmById(film_id);
        return Response.status(Response.Status.OK).entity(filmDTO).build();
    }

    @POST
    public Response addNewFilm(@Valid FilmDTO filmDTO) {
        FilmDTO newDTO = filmService.addNewFilm(filmDTO);
        return Response.status(Response.Status.CREATED).entity(newDTO).build();
    }

    @PATCH
    @Path("/{film_id}")
    public Response updateFilm(@PathParam("film_id") long film_id, @Valid FilmDTO filmDTO) {
        FilmDTO updatedDTO = filmService.updateFilm(film_id, filmDTO);
        return Response.status(Response.Status.OK).entity(updatedDTO).build();
    }

    @DELETE
    @Path("/{film_id}")
    public Response deleteFilm(@PathParam("film_id") long film_id) {
        filmService.deleteFilm(film_id);
        return Response.noContent().build();
    }

    // Assign Film to Actor
    @PUT
    @Path("/{film_id}/actors/{actor_id}")
    public Response assignFilmToActor(
            @PathParam("film_id") Long film_id,
            @PathParam("actor_id") Long actor_id) {
        FilmDTO filmDTO = filmService.assignFilmToActor(film_id, actor_id);

        return Response.status(Response.Status.OK).entity(filmDTO).build();
    }
}
