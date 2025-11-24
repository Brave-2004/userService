package service.impl;

import dto.UserDto;
import lombok.RequiredArgsConstructor;
import mapper.UserMapper;
import org.springframework.stereotype.Service;
import repository.UserRepository;
import service.UserService;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    @Override
    public List<UserDto> readAll() {
        return List.of();
    }

    @Override
    public UserDto registration() {
        return null;
    }

    @Override
    public UserDto findById(UUID id) {
        return null;
    }

    @Override
    public UserDto update(UUID id, UserDto userDto) {
        return null;
    }

    @Override
    public void delete(UUID id) {

    }
}
