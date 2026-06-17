package service;

import java.util.List;

import dto.UserLoginDTO;
import dto.UserRegistrationDTO;
import dto.UserResponseDTO;
import entity.Role;
import entity.User;
import io.quarkus.elytron.security.common.BcryptUtil;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotAuthorizedException;
import mapper.UserMapper;

@ApplicationScoped
public class UserService {

    @Inject
    UserMapper userMapper;

    // GetAllUser
    public List<UserResponseDTO> getAllUsersDTO() {
       List<User> users = User.listAll();
       return users.stream()
                    .map(userMapper::toResponseDTO)
                    .toList();
    } 

    // UserRegistration
    @Transactional
    public void registerUser(UserRegistrationDTO registrationDTO) {

        User user = userMapper.userRegisterToEntity(registrationDTO);

        String hashedPassword = BcryptUtil.bcryptHash(registrationDTO.password());
        user.password = hashedPassword;
        user.role = Role.CUSTOMER;
        user.persist();
    }
    
    @Transactional
    public User createAdmin() {
        String hashedPassword = BcryptUtil.bcryptHash("admin");
        User user = new User();
        user.username = "admin";
        user.user_email = "admin@dvdrental.com";
        user.password = hashedPassword;
        user.role = Role.ADMIN;
        user.persist();
        return user;
    }

    @Transactional
    public UserResponseDTO loginUser(UserLoginDTO loginDTO) {
        User user = User.find("username", loginDTO.username())
                        .firstResult();

        if (user == null) {
            throw new NotAuthorizedException("Invalid Credentials!");
        }
        boolean passwordMatches = BcryptUtil.matches(
                loginDTO.password(), user.password
                );
        
        if(!passwordMatches) {
            throw new NotAuthorizedException("Invalid Credentials!");
        }

        return userMapper.toResponseDTO(user);
    }
}

