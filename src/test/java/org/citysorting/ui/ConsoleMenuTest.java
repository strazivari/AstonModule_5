package org.citysorting.ui;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import static org.junit.jupiter.api.Assertions.*;

class ConsoleMenuTest {
    @TempDir
    Path folder;

    private void runMenu(String commands) {
        InputStream original = System.in;
        try {
            System.setIn(new ByteArrayInputStream(commands.getBytes(StandardCharsets.UTF_8)));
            new ConsoleMenu().run();
        } finally {
            System.setIn(original);
        }
    }

    @Test
    void exitsWhenZeroIsSelected() {
        assertDoesNotThrow(() -> runMenu("0\n"));
    }

    @Test
    void missingFileDoesNotCrashMenu() throws Exception {
        Path valid = folder.resolve("cities.csv");
        Files.writeString(valid, "Berlin;3850003;1237\n");

        String commands = "1\n3\n1\n" + folder.resolve("missing.csv")
                + "\n\n1\n" + valid + "\n\n0\n";

        assertDoesNotThrow(() -> runMenu(commands));
    }
}

