package org.citysorting.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CityTest {
    private City city(String name, int population, int year) {
        return City.builder().name(name).population(population).foundedYear(year).build();
    }

    @Test
    void builderCreatesCity() {
        City city = city("Рим", 100, -753);
        assertEquals("Рим", city.getName());
        assertEquals(100, city.getPopulation());
        assertEquals(-753, city.getFoundedYear());
    }

    @Test
    void equalCitiesHaveEqualHashCodes() {
        City first = city("Рим", 100, -753);
        City second = city("Рим", 100, -753);
        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void equalityUsesAllFields() {
        City first = city("Рим", 100, -753);
        assertNotEquals(first, city("Рим", 101, -753));
        assertNotEquals(first, city("Рим", 100, -752));
        assertNotEquals(first, city("рим", 100, -753));
    }
}
