package ru.yandex.practicum.filmorate.storage;

import org.springframework.stereotype.Component;
import ru.yandex.practicum.filmorate.model.Film;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;


@Component
public class FilmStorage {

    private final Map<Long, Film> films =
            new HashMap<>();

    public Collection<Film> findAll() {
        return films.values();
    }

    public Film save(Film film) {
        films.put(
                film.getId(),
                film
        );

        return film;
    }

    public boolean exists(Long id) {
        return films.containsKey(id);
    }
}