package ru.yandex.practicum.filmorate.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.yandex.practicum.filmorate.exception.NotFoundException;
import ru.yandex.practicum.filmorate.model.User;
import ru.yandex.practicum.filmorate.storage.UserStorage;

import java.time.LocalDate;
import java.util.Collection;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserService {

    private final UserStorage userStorage;

    private long nextId = 1;

    public Collection<User> getAllUsers() {
        return userStorage.findAll();
    }

    public User createUser(User user) {

        validate(user);

        user.setId(nextId++);

        if (user.getName() == null || user.getName().isBlank()) {
            user.setName(user.getLogin());
        }

        log.info("Создан пользователь {}", user);

        return userStorage.save(user);
    }

    public User updateUser(User user) {

        validate(user);

        if (!userStorage.exists(user.getId())) {
            throw new NotFoundException("Пользователь не найден");
        }

        if (user.getName() == null || user.getName().isBlank()) {
            user.setName(user.getLogin());
        }

        log.info("Обновлен пользователь {}", user);

        return userStorage.save(user);
    }

    private void validate(User user) {

        if (user.getLogin() == null || user.getLogin().contains(" ")) {
            throw new IllegalArgumentException("Логин не может быть пустым или содержать пробелы");
        }

        if (user.getBirthday() != null && user.getBirthday().isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Дата рождения не может быть в будущем");
        }
    }
}