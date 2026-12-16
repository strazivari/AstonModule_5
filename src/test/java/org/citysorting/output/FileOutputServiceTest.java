package org.citysorting.output;

import org.citysorting.model.City;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class FileOutputServiceTest {
    @TempDir
    Path folder;

    @Test
    void appendsCitiesWithoutDeletingExistingText() throws Exception {
        Path file = folder.resolve("cities.csv");
        Files.writeString(file, "old"); // Специально без переноса строки.
        var city = City.builder().name("Рим").population(100).foundedYear(-753).build();
        var service = new FileOutputService();
        service.append(List.of(city), file);
        service.append(List.of(city), file);
        assertEquals(List.of("old", "Рим;100;-753", "Рим;100;-753"), Files.readAllLines(file));
    }

    @Test
    void appendsCountTwice() throws Exception {
        Path file = folder.resolve("count.csv");
        var city = City.builder().name("Рим").population(100).foundedYear(-753).build();
        var service = new FileOutputService();
        service.appendCount(city, 2, file);
        service.appendCount(city, 0, file);
        assertEquals(List.of("Рим;100;-753;2", "Рим;100;-753;0"), Files.readAllLines(file));
    }

    @Test
    void rejectsNegativeCount() {
        var city = City.builder().name("Рим").population(100).foundedYear(-753).build();
        assertThrows(IllegalArgumentException.class,
                () -> new FileOutputService().appendCount(city, -1, folder.resolve("count.csv")));
    }
}

