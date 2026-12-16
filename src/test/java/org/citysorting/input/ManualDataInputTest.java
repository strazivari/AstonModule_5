package org.citysorting.input;

import org.junit.jupiter.api.Test;
import java.util.Scanner;
import static org.junit.jupiter.api.Assertions.*;

class ManualDataInputTest {
    @Test
    void readsFieldsAndDoesNotCloseScanner() throws Exception {
        Scanner scanner = new Scanner("Рим\n100\n-753\nnext\n");
        var cities = new ManualDataInput(scanner).fill(1);
        assertEquals("Рим", cities.get(0).getName());
        assertEquals("next", scanner.nextLine());
    }

    @Test
    void asksAgainAfterInvalidCity() throws Exception {
        Scanner scanner = new Scanner("Рим\n100\n0\nРим\n100\n-753\n");
        var cities = new ManualDataInput(scanner).fill(1);
        assertEquals(1, cities.size());
        assertEquals(-753, cities.get(0).getFoundedYear());
    }
}

