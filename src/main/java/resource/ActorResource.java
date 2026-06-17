package resource;

import java.util.List;

import dto.ActorDTO;
import io.quarkus.security.Authenticated;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.PATCH;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import service.ActorService;

@Path("/actors")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@Authenticated
public class ActorResource {

    @Inject
    ActorService actorService;

    @GET
    @Path("/public/lists")
    public Response getAllActorsDTO() {
        List<ActorDTO> actorDTOs = actorService.getAllActorsDTO();
        return Response.status(Response.Status.OK).entity(actorDTOs).build();
    }

    @GET
    @Path("/public/{actor_id}")
    public Response getActorById(@PathParam("actor_id") Long actor_id) {
        ActorDTO actorDTO = actorService.getActorById(actor_id);

        return Response.status(Response.Status.OK).entity(actorDTO).build();
    }

    @POST
    public Response addNewActor(@Valid ActorDTO actorDTO) {
        ActorDTO newDTO = actorService.adaNewActor(actorDTO);
        return Response.status(Response.Status.CREATED).entity(newDTO).build();
    }

    @PATCH
    @Path("/{actor_id}")
    public Response updateActor(Long actor_id, @Valid ActorDTO actorDTO) {
        ActorDTO updatedDTO = actorService.updateActor(actor_id, actorDTO);
        return Response.status(Response.Status.OK).entity(updatedDTO).build();
    }

    @DELETE
    @Path("/{actor_id}")
    public Response deleteActor(@PathParam("actor_id") Long actor_id) {
        actorService.deleteActor(actor_id);
        return Response.noContent().build();
    }
}
