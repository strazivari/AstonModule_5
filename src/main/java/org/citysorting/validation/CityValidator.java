package org.citysorting.validation;

import java.util.regex.Pattern;

public final class CityValidator {

    private static final Pattern NAME_PATTERN =
            Pattern.compile("^[A-Za-zА-Яа-яЁё][A-Za-zА-Яа-яЁё\\s-]{1,49}$");
    private static final int MIN_YEAR = 862;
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
        if (foundedYear < MIN_YEAR || foundedYear > MAX_YEAR) {
            throw new IllegalArgumentException(
                    "Год основания должен быть в диапазоне [" + MIN_YEAR + ", " + MAX_YEAR + "]: " + foundedYear);
        }
    }
}
