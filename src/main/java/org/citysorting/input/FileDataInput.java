package org.citysorting.input;

import org.citysorting.collection.CustomArrayList;
import org.citysorting.model.City;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;
import java.util.Scanner;
import java.util.function.Supplier;

public final class FileDataInput implements DataInput {
    private final Supplier<Path> pathSource;

    public FileDataInput(Path path) {
        Objects.requireNonNull(path, "Путь к файлу");
        pathSource = () -> path;
    }

    /**
     * Для существующего меню. Общий Scanner остаётся открытым.
     */
    public FileDataInput(Scanner scanner) {
        Objects.requireNonNull(scanner, "Scanner");
        pathSource = () -> {
            System.out.print("Путь к файлу UTF-8 (название;население;год): ");
            if (!scanner.hasNextLine()) {
                throw new IllegalArgumentException("Путь к файлу не введён");
            }
            String path = scanner.nextLine().strip();
            if (path.isEmpty()) {
                throw new IllegalArgumentException("Путь к файлу не может быть пустым");
            }
            return Path.of(path);
        };
    }

    @Override
    public CustomArrayList<City> fill(int length) {
        try {
            Path path = pathSource.get();
            if (!Files.isRegularFile(path)) {
                throw new IOException("Файл не найден или указан каталог: " + path);
            }
            CustomArrayList<City> collection = CityParser.parseLines(Files.lines(path, StandardCharsets.UTF_8))
                    .limit(length)
                    .collect(CustomArrayList::new, CustomArrayList::add, CustomArrayList::addAll);
            if (collection.size() < length) {
                throw new IOException("В файле меньше записей, чем запрошено: " + collection.size() + " из " + length);
            }
            return collection;
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
