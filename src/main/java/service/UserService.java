package service;

import dto.UserDto;

import java.util.List;
import java.util.UUID;

public interface UserService {
    List<UserDto> readAll();
    UserDto registration();
    UserDto findById(UUID id);
    UserDto update(UUID id,UserDto userDto);
    void delete(UUID id);
}
