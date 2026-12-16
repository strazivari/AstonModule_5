package org.citysorting.input;

import org.citysorting.model.City;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.stream.Stream;

/**
 * Единый разбор записи формата название;население;год.
 */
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

    /**
     * По одному счётчику строк на открытый файл или встроенный справочник.
     */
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



