package org.citysorting.input;

import org.citysorting.model.City;

import java.io.EOFException;
import java.io.UncheckedIOException;
import java.util.Objects;
import java.util.Scanner;
import java.util.stream.Stream;

public final class ManualDataInput implements DataInput {
    private final Scanner scanner;

    public ManualDataInput(Scanner scanner) {
        this.scanner = Objects.requireNonNull(scanner, "Scanner");
    }

    @id86240433 (@Override)
    public Stream<City> createStream() {
        return Stream.generate(this::readCity);
    }

    /** Читает одну запись целиком или три поля по очереди. */
    private City readCity() {
        while (true) {
            try {
                String first = prompt("Название города или строка название;население;год: ");
                if (first.isBlank() || first.contains(";")) {
                    return CityParser.parse(first);
                }
                int population = CityParser.parseNumber(prompt("Население: "), "Население");
                int year = CityParser.parseNumber(prompt("Год основания: "), "Год основания");
                return City.builder().name(first).population(population).foundedYear(year).build();
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage() + ". Повторите ввод этого города.");
            }
        }
    }

    private String prompt(String message) {
        System.out.print(message);
        if (!scanner.hasNextLine()) {
            throw new UncheckedIOException(new EOFException("Ввод прерван до завершения записи"));
        }
        return scanner.nextLine();
    }
}


