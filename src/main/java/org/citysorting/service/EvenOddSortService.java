package org.citysorting.service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import org.citysorting.model.City;

public final class EvenOddSortService {

    private EvenOddSortService() {
    }

    public static void sortEvenPopulation(List<City> cities) {
        List<City> evenCities = cities.stream()
                .filter(city -> city.getPopulation() % 2 == 0)
                .sorted(Comparator.comparingInt(City::getPopulation))
                .collect(Collectors.toList());

        int evenIndex = 0;
        for (int i = 0; i < cities.size(); i++) {
            if (cities.get(i).getPopulation() % 2 == 0) {
                cities.set(i, evenCities.get(evenIndex++));
            }
        }
    }
}
