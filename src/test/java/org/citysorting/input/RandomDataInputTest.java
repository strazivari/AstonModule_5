package org.citysorting.input;

import org.citysorting.validation.CityValidator;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RandomDataInputTest {
    @Test
    void returnsRequestedNumber() {
        assertEquals(1, new RandomDataInput().fill(1).size());
        assertEquals(100, new RandomDataInput().fill(100).size());
    }

    @Test
    void allGeneratedCitiesAreValid() {
        var cities = new RandomDataInput().fill(20);
        for (var city : cities) {
            assertDoesNotThrow(() -> CityValidator.validate(
                    city.getName(), city.getPopulation(), city.getFoundedYear()));
        }
    }
}
