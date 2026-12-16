package org.citysorting.input;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;
import java.io.UncheckedIOException;
import static org.junit.jupiter.api.Assertions.*;

class FileDataInputTest {
    @TempDir
    Path folder;

    private FileDataInput input(Path file) {
        return new FileDataInput(new Scanner(file + "\n"));
    }

    @Test
    void readsRequestedNumber() throws Exception {
        Path file = folder.resolve("cities.csv");
        Files.writeString(file, "Рим;100;-753\nМосква;200;1147\n");
        var cities = input(file).fill(1);
        assertEquals(1, cities.size());
        assertEquals("Рим", cities.get(0).getName());
    }

    @Test
    void doesNotReturnPartialList() throws Exception {
        Path file = folder.resolve("short.csv");
        Files.writeString(file, "Рим;100;-753\n");
        // Запрошены две записи. Нельзя молча вернуть только одну.
        assertThrows(UncheckedIOException.class, () -> input(file).fill(2));
    }

    @Test
    void missingFileIsRejected() {
        Path file = folder.resolve("missing.csv");
        assertThrows(UncheckedIOException.class, () -> input(file).fill(1));
    }

    @Test
    void invalidRecordIsRejected() throws Exception {
        Path file = folder.resolve("bad.csv");
        Files.writeString(file, "Рим;abc;-753\n");
        assertThrows(UncheckedIOException.class, () -> input(file).fill(1));
    }
}
