package org.citysorting.input;

import org.citysorting.model.City;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;
import java.util.Scanner;
import java.util.function.Supplier;
import java.util.stream.Stream;

public final class FileDataInput implements DataInput {
    private final Supplier<Path> pathSource;

    public FileDataInput(Path path) {
        Objects.requireNonNull(path, "Путь к файлу");
        pathSource = () -> path;
    }

    /** Для существующего меню. Общий Scanner остаётся открытым. */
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

    @id86240433 (@Override)
    public Stream<City> createStream() throws IOException {
        Path path = pathSource.get();
        if (!Files.isRegularFile(path)) {
            throw new IOException("Файл не найден или указан каталог: " + path);
        }
        return CityParser.parseLines(Files.lines(path, StandardCharsets.UTF_8));
    }
}


