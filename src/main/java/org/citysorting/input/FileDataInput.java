package org.citysorting.input;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import org.citysorting.collection.CustomArrayList;
import org.citysorting.model.City;
import org.citysorting.validation.CityValidator;

public class FileDataInput implements DataInput {

    private final Scanner scanner;

    public FileDataInput(Scanner scanner) {
        this.scanner = scanner;
    }

    @Override
    public CustomArrayList<City> fill(int length) {
        System.out.print("Введите путь к файлу (формат строки: Название;Население;Год): ");
        String path = scanner.nextLine().trim();

        List<String> lines;
        try (Stream<String> fileLines = Files.lines(Path.of(path))) {
            lines = fileLines.map(String::trim).filter(line -> !line.isEmpty()).toList();
        } catch (IOException e) {
            throw new IllegalArgumentException("Не удалось прочитать файл: " + e.getMessage(), e);
        }

        List<String> errors = new ArrayList<>();
        CustomArrayList<City> cities = IntStream.range(0, lines.size())
                .mapToObj(i -> parse(lines.get(i), i + 1, errors))
                .filter(Objects::nonNull)
                .limit(length)
                .collect(CustomArrayList::new, CustomArrayList::add, CustomArrayList::addAll);

        errors.forEach(System.out::println);
        if (cities.isEmpty()) {
            throw new IllegalArgumentException("Файл не содержит корректных городов");
        }
        return cities;
    }

    private City parse(String line, int lineNumber, List<String> errors) {
        String[] parts = line.split(";");
        if (parts.length != 3) {
            errors.add("Строка " + lineNumber + ": ожидается формат 'Название;Население;Год'");
            return null;
        }
        try {
            String name = parts[0].trim();
            int population = Integer.parseInt(parts[1].trim());
            int year = Integer.parseInt(parts[2].trim());
            CityValidator.validate(name, population, year);
            return City.builder().name(name).population(population).foundedYear(year).build();
        } catch (IllegalArgumentException e) {
            errors.add("Строка " + lineNumber + ": " + e.getMessage());
            return null;
        }
    }
}