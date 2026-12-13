package org.citysorting.service;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;
import org.citysorting.model.City;

public class CityFileWriter {

    private final Path path;

    public CityFileWriter(String path) {
        this.path = Path.of(path);
    }

    public void append(List<City> cities) throws IOException {
        Files.createDirectories(path.getParent());
        try (BufferedWriter writer = Files.newBufferedWriter(
                path, StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {
            for (City city : cities) {
                writer.write(city.getName() + ";" + city.getPopulation() + ";" + city.getFoundedYear());
                writer.newLine();
            }
        }
        System.out.println("Результат добавлен в файл: " + path.toAbsolutePath());
    }
}
