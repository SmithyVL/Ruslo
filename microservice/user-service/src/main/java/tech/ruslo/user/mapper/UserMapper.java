package tech.ruslo.user.mapper;

import tech.ruslo.user.database.entity.User;
import tech.ruslo.user.dto.UserDto;

public final class UserMapper {
    private UserMapper() {
    }

    public static User toEntity(UserDto dto) {
        return User.builder()
                .id(dto.id())
                .username(dto.username())
                .password(dto.passwordHash())
                .createdDate(dto.createdDate())
                .build();
    }

    public static UserDto toDto(User entity) {
        return new UserDto(entity.getId(), entity.getUsername(), entity.getPassword(), entity.getCreatedDate());
    }
}