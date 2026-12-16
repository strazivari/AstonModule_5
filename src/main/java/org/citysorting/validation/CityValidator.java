package org.citysorting.validation;

import java.time.Year;
import java.util.regex.Pattern;

/**
 * Общие правила для всех источников и прямого вызова City.Builder.
 */
public final class CityValidator {
    private static final Pattern FORBIDDEN = Pattern.compile(";|\\R");

    private CityValidator() {
    }

    public static void validate(String name, int population, int foundedYear) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Введите название города");
        }
        if (name.matches(".*\\d.*")) {
            throw new IllegalArgumentException("Название города должно состоять из букв");
        }
        // Проверяем до strip(), иначе перенос строки на краю останется незамеченным.
        if (FORBIDDEN.matcher(name).find()) {
            throw new IllegalArgumentException("Название не должно содержать точку с запятой или перенос строки");
        }
        if (population < 0) {
            throw new IllegalArgumentException("Население не может быть отрицательным");
        }
        if (foundedYear == 0) {
            throw new IllegalArgumentException("Нулевого года нет. Годы до нашей эры вводите со знаком минус");
        }
        int currentYear = Year.now().getValue();
        if (foundedYear > currentYear) {
            throw new IllegalArgumentException("Год основания не может быть позже " + currentYear);
        }
    }
}
