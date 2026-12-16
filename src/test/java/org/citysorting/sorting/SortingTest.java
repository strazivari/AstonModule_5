package org.citysorting.sorting;

import org.citysorting.collection.CustomArrayList;
import org.citysorting.model.City;
import org.junit.jupiter.api.Test;
import java.util.Comparator;
import static org.junit.jupiter.api.Assertions.*;

class SortingTest {
    private CustomArrayList<City> cities() {
        CustomArrayList<City> list = new CustomArrayList<>();
        list.add(City.builder().name("Z").population(80).foundedYear(1950).build());
        list.add(City.builder().name("B").population(21).foundedYear(1920).build());
        list.add(City.builder().name("A").population(4).foundedYear(-10).build());
        return list;
    }

    @Test
    void sortsByName() {
        var list = cities();
        new DefaultSortStrategy().sort(list, Comparator.comparing(City::getName));
        assertEquals("A", list.get(0).getName());
        assertEquals("B", list.get(1).getName());
        assertEquals("Z", list.get(2).getName());
    }

    @Test
    void sortsByPopulation() {
        var list = cities();
        new DefaultSortStrategy().sort(list, Comparator.comparingInt(City::getPopulation));
        assertEquals(4, list.get(0).getPopulation());
        assertEquals(21, list.get(1).getPopulation());
        assertEquals(80, list.get(2).getPopulation());
    }

    @Test
    void sortsByYear() {
        var list = cities();
        new DefaultSortStrategy().sort(list, Comparator.comparingInt(City::getFoundedYear));
        assertEquals(-10, list.get(0).getFoundedYear());
        assertEquals(1920, list.get(1).getFoundedYear());
        assertEquals(1950, list.get(2).getFoundedYear());
    }

    @Test
    void evenSortKeepsOddCityInPlace() {
        var list = cities();
        City odd = list.get(1);
        new EvenSortStrategy().sort(list, Comparator.comparingInt(City::getPopulation));
        assertEquals(4, list.get(0).getPopulation());
        assertSame(odd, list.get(1));
        assertEquals(80, list.get(2).getPopulation());
    }

    @Test
    void handlesEmptyAndSingleLists() {
        var list = new CustomArrayList<City>();
        var sort = new DefaultSortStrategy();
        assertDoesNotThrow(() -> sort.sort(list, Comparator.comparing(City::getName)));
        City city = City.builder().name("A").population(1).foundedYear(1).build();
        list.add(city);
        sort.sort(list, Comparator.comparing(City::getName));
        assertEquals(1, list.size());
        assertSame(city, list.get(0));
    }

    @Test
    void contextCanChangeStrategy() {
        var list = cities();
        SortContext context = new SortContext(new EvenSortStrategy());
        context.sort(list, Comparator.comparingInt(City::getPopulation));
        assertEquals(21, list.get(1).getPopulation());
        context.setStrategy(new DefaultSortStrategy());
        context.sort(list, Comparator.comparingInt(City::getPopulation).reversed());
        assertEquals(80, list.get(0).getPopulation());
        assertEquals(4, list.get(2).getPopulation());
    }
}

