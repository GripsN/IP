package ru.ulstu.is.server.service;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import ru.ulstu.is.server.dto.UserRq;
import ru.ulstu.is.server.dto.UserRs;
import ru.ulstu.is.server.entity.UserEntity;
import ru.ulstu.is.server.entity.UserRole;
import ru.ulstu.is.server.repository.UserRepository;

@Service
@Transactional(readOnly = true)
public class UserService {
    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public List<UserRs> all() {
        return repository.findAll().stream().map(UserRs::from).toList();
    }

    private UserEntity entity(Long id) {
        return repository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Пользователь не найден"));
    }

    public UserRs one(Long id) {
        return UserRs.from(entity(id));
    }

    private void fill(UserEntity entity, UserRq request) {
        boolean duplicate = repository.findAll().stream().anyMatch(user ->
                !user.getId().equals(entity.getId()) &&
                (user.getUsername().equalsIgnoreCase(request.username()) ||
                 user.getEmail().equalsIgnoreCase(request.email())));
        if (duplicate) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Логин или email уже занят");
        }
        entity.setUsername(request.username());
        entity.setEmail(request.email());
    }

    @Transactional
    public UserRs create(UserRq request) {
        UserEntity entity = new UserEntity();
        entity.setRole(UserRole.CLIENT);
        fill(entity, request);
        return UserRs.from(repository.save(entity));
    }

    @Transactional
    public UserRs update(Long id, UserRq request) {
        UserEntity entity = entity(id);
        fill(entity, request);
        return UserRs.from(repository.save(entity));
    }

    @Transactional
    public void delete(Long id) {
        repository.delete(entity(id));
    }
}
