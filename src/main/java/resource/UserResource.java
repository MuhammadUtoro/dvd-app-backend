package resource;

import java.util.List;
import java.util.Map;

import dto.UserLoginDTO;
import dto.UserRegistrationDTO;
import dto.UserResponseDTO;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import service.UserService;

@Path("/users")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class UserResource {

    @Inject
    UserService userService;

    @GET
    public Response getAllUsersDTO() {
        List<UserResponseDTO> userDTOs = userService.getAllUsersDTO();
        return Response.ok(userDTOs).build();
    }

    @POST
    @Path("/admin")
    public Response createAdmin() {
        userService.createAdmin();
        return Response.ok(
                Map.of("message", "admin created!")).build();
    }

    @POST
    public Response createUser(UserRegistrationDTO registrationDTO) {
        userService.registerUser(registrationDTO);
        return Response.ok(
                Map.of("message", "user created!")).build();
    }

    @POST
    @Path("/login")
    public Response loginUser(UserLoginDTO loginDTO) {
        UserResponseDTO userDTO = userService.loginUser(loginDTO);
        return Response.ok(
                Map.of("message", "Welcome " + userDTO.username())
                ).build();
    }

}
