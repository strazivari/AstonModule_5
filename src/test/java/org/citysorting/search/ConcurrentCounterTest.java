package org.citysorting.search;

import org.citysorting.model.City;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ConcurrentCounterTest {
    @Test
    void countsNumbers() {
        long count = new ConcurrentCounter<Integer>().count(List.of(1, 2, 1, 3, 1), 1);
        assertEquals(3, count);
    }

    @Test
    void handlesEmptyListAndMissingElement() {
        ConcurrentCounter<Integer> counter = new ConcurrentCounter<>();
        assertEquals(0, counter.count(List.of(), 1));
        assertEquals(0, counter.count(List.of(2, 3), 1));
    }

    @Test
    void comparesCityValues() {
        List<City> list = List.of(
                City.builder().name("Рим").population(100).foundedYear(-753).build(),
                City.builder().name("Рим").population(100).foundedYear(-753).build(),
                City.builder().name("Рим").population(101).foundedYear(-753).build());
        long count = new ConcurrentCounter<City>().count(list, City.builder().name("Рим").population(100).foundedYear(-753).build());
        assertEquals(2, count);
    }
}

