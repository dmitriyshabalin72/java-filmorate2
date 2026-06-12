package ru.yandex.practicum.filmorate.validator;

import ru.yandex.practicum.filmorate.exception.ValidationException;

import java.time.LocalDate;

public final class ReleaseDateValidator {

    private static final LocalDate FIRST_FILM_DATE =
            LocalDate.of(1895, 12, 28);

    private ReleaseDateValidator() {
    }

    public static void validate(LocalDate releaseDate) {

        if (releaseDate == null
                || releaseDate.isBefore(FIRST_FILM_DATE)) {

            throw new ValidationException(
                    "Дата релиза не может быть раньше 28.12.1895"
            );
        }
    }
}