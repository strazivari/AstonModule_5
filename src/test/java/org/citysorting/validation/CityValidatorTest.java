package org.citysorting.validation;

import org.junit.jupiter.api.Test;
import java.time.Year;
import static org.junit.jupiter.api.Assertions.*;

class CityValidatorTest {
    @Test
    void acceptsPositivePopulationAndBcYear() {
        assertDoesNotThrow(() -> CityValidator.validate("Рим", 100, -753));
    }

    @Test
    void rejectsZeroAndFutureYear() {
        assertThrows(IllegalArgumentException.class,
                () -> CityValidator.validate("Рим", 100, 0));
        assertThrows(IllegalArgumentException.class,
                () -> CityValidator.validate("Рим", 100, Year.now().getValue() + 1));
    }

    @Test
    void rejectsEmptyNameAndNegativePopulation() {
        assertThrows(IllegalArgumentException.class,
                () -> CityValidator.validate(" ", 100, 1));
        assertThrows(IllegalArgumentException.class,
                () -> CityValidator.validate("Рим", -1, 1));
    }
}
