package ru.yandex.practicum.filmorate.service;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.yandex.practicum.filmorate.exception.NotFoundException;
import ru.yandex.practicum.filmorate.model.Film;
import ru.yandex.practicum.filmorate.storage.FilmStorage;
import ru.yandex.practicum.filmorate.validator.ReleaseDateValidator;

import java.util.Collection;

@Service
@RequiredArgsConstructor
@Slf4j
public class FilmService {

    private final FilmStorage filmStorage;

    private long nextId = 1;

    public Collection<Film> getAllFilms() {
        return filmStorage.findAll();
    }

    public Film createFilm(Film film) {

        ReleaseDateValidator.validate(film.getReleaseDate());

        film.setId(nextId++);

        log.info("Создан фильм {}", film);

        return filmStorage.save(film);
    }

    public Film updateFilm(Film film) {

        ReleaseDateValidator.validate(film.getReleaseDate());

        if (!filmStorage.exists(film.getId())) {
            throw new NotFoundException("Фильм не найден");
        }

        log.info("Обновлен фильм {}", film);

        return filmStorage.save(film);
    }
}