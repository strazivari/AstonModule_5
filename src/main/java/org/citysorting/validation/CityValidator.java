package org.citysorting.input;

import org.citysorting.model.City;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.stream.Stream;

/** Единый разбор записи формата название;население;год. */
public final class CityParser {
    private CityParser() {
    }

    public static City parse(String line) {
        if (line == null || line.isBlank()) {
            throw new IllegalArgumentException("Пустая запись о городе");
        }
        // Сохраняем пустое поле в конце, чтобы заметить лишний разделитель.
        String[] fields = line.split(";", -1);
        if (fields.length != 3) {
            throw new IllegalArgumentException("Ожидаются три поля в формате название;население;год");
        }
        return parse(fields[0], fields[1], fields[2]);
    }

    private static City parse(String name, String population, String year) {
        return City.builder()
                .name(name)
                .population(parseNumber(population, "Население"))
                .foundedYear(parseNumber(year, "Год основания"))
                .build();
    }

    static int parseNumber(String field, String label) {
        try {
            return Integer.parseInt(field.strip());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Поле «" + label + "» должно содержать целое число в диапазоне int", e);
        }
    }

    /** По одному счётчику строк на открытый файл или встроенный справочник. */
    static Stream<City> parseLines(Stream<String> lines) {
        RowParser rows = new RowParser();
        return lines.sequential().map(rows::parse);
    }

    private static final class RowParser {
        private long number;

        City parse(String line) {
            number++;
            if (number == 1 && line.startsWith("\uFEFF")) {
                line = line.substring(1);
            }
            try {
                return CityParser.parse(line);
            } catch (IllegalArgumentException e) {
                throw new UncheckedIOException(new IOException("Строка " + number + ": " + e.getMessage(), e));
            }
        }
    }
}


package org.citysorting.validation;

import java.time.Year;
import java.util.regex.Pattern;

/** Общие правила для всех источников и прямого вызова City.Builder. */
public final class CityValidator {
    private static final Pattern FORBIDDEN = Pattern.compile(";|\\R");

    private CityValidator() {
    }

    public static void validate(String name, int population, int foundedYear) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Введите название города");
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




