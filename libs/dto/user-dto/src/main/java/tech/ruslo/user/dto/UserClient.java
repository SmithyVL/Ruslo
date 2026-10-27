package tech.ruslo.user.dto;

public interface UserClient {
    UserDto save(UserDto user);

    UserDto find(String username);
}