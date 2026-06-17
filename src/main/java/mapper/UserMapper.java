package mapper;


import dto.UserRegistrationDTO;
import dto.UserResponseDTO;
import entity.User;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class UserMapper {
    
    public User userRegisterToEntity(UserRegistrationDTO registrationDTO) {
        // We need to hash password before persisting 
        User user = new User();
        user.username = registrationDTO.username();
        user.user_email = registrationDTO.user_email();
        user.password = registrationDTO.password();

        return user;
    }

    public UserResponseDTO toResponseDTO(User user) {
        return new UserResponseDTO(
                user.user_id,
                user.username
                );
    }

}

