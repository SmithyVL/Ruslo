package tech.ruslo.user.service;

import tech.ruslo.user.database.entity.User;

public interface UserService {
    User saveUser(User user);

    User findUser(Long id);

    User findUser(String username);
}