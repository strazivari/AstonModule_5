package org.citysorting.validation;

import java.util.regex.Pattern;

/**
 * Валидация данных города.
 * Вызывается из Builder перед созданием объекта City.
 */
public final class CityValidator {

    private static final Pattern NAME_PATTERN =
            Pattern.compile("^[A-Za-zА-Яа-яЁё][A-Za-zА-Яа-яЁё\\s-]{1,49}$");

    /** Древнейшие города (Иерихон, Дамаск) основаны задолго до нашей эры. */
    private static final int MIN_YEAR = -10000;
    /** Верхняя граница — текущий год. */
    private static final int MAX_YEAR = 2026;

    private CityValidator() {
    }

    public static void validate(String name, int population, int foundedYear) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название города не может быть пустым");
        }
        if (!NAME_PATTERN.matcher(name.trim()).matches()) {
            throw new IllegalArgumentException(
                    "Название должно состоять из букв, пробелов и дефисов (2-50 символов): " + name);
        }
        if (population <= 0) {
            throw new IllegalArgumentException("Население должно быть положительным числом: " + population);
        }
        if (foundedYear == 0) {
            throw new IllegalArgumentException(
                    "Года основания 0 не существует: после 1 года до н. э. идёт сразу 1 год н. э.");
        }
        if (foundedYear < MIN_YEAR || foundedYear > MAX_YEAR) {
            throw new IllegalArgumentException(
                    "Год основания должен быть в диапазоне [" + MIN_YEAR + ", " + MAX_YEAR + "]: " + foundedYear);
        }
    }
}
