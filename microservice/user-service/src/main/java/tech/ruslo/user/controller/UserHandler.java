package tech.ruslo.user.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tech.ruslo.user.dto.UserDto;
import tech.ruslo.user.service.UserService;

import static tech.ruslo.user.mapper.UserMapper.toDto;
import static tech.ruslo.user.mapper.UserMapper.toEntity;

@RequiredArgsConstructor
@Service
public class UserHandler {
    private final UserService userService;

    public UserDto save(UserDto userDto) {
        return toDto(userService.saveUser(toEntity(userDto)));
    }

    public UserDto find(String username) {
        return toDto(userService.findUser(username));
    }

    public UserDto find(long id) {
        return toDto(userService.findUser(id));
    }
}