package tech.ruslo.user.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.ruslo.core.exceptions.DuplicateException;
import tech.ruslo.core.exceptions.NotFoundException;
import tech.ruslo.user.database.entity.User;
import tech.ruslo.user.database.repository.UserRepository;

import static tech.ruslo.user.exception.UserErrors.USER_ALREADY_EXISTS;
import static tech.ruslo.user.exception.UserErrors.USER_NOT_FOUND;

@RequiredArgsConstructor
@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    @Override
    @Transactional
    public User saveUser(User user) {
        if (exists(user)) {
            throw new DuplicateException(USER_ALREADY_EXISTS.format(user.getUsername()));
        }
        return userRepository.save(user);
    }

    @Override
    @Transactional(readOnly = true)
    public User findUser(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(USER_NOT_FOUND.format(id)));
    }

    @Override
    @Transactional(readOnly = true)
    public User findUser(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new NotFoundException(USER_NOT_FOUND.format(username)));
    }

    private boolean exists(User user) {
        return user.getId() == null
                ? userRepository.existsByUsername(user.getUsername())
                : userRepository.existsById(user.getId()) || userRepository.existsByUsername(user.getUsername());
    }
}