package mapper;

import dto.UserDto;
import model.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper implements BasicMapper<User, UserDto> {
    @Override
    public User toDto(UserDto userDto) {
        return new User(
               userDto.getUserName(),
                userDto.getEmail(),
                userDto.getPhoneNumber(),
                userDto.getFirstName(),
                userDto.getLastName(),
                userDto.getPassport(),
                userDto.getStatus()
        );
    }
    @Override
    public UserDto toEntity(User user) {
        return new UserDto(
                user.getUserName(),
                user.getEmail(),
                user.getPhoneNumber(),
                user.getFirstName(),
                user.getLastName(),
                user.getPassport(),
                user.getStatus()
        );
    }
}
