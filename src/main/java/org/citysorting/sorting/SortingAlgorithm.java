package org.citysorting.sorting;

import org.citysorting.collection.CustomArrayList;
import org.citysorting.model.City;

import java.util.Comparator;

public class SortingAlgorithm {

    private SortingAlgorithm() {
    }

    public static void selectionSort(CustomArrayList<City> cities, Comparator<City> comparator) {
        if (cities == null || cities.size() <= 1 || comparator == null) {
            return;
        }

        for (int i = 0; i < cities.size() - 1; i++) {
            for (int j = i + 1; j < cities.size(); j++) {
                if (comparator.compare(cities.get(i), cities.get(j)) > 0) {
                    City temp = cities.get(i);
                    cities.set(i, cities.get(j));
                    cities.set(j, temp);
                }
            }
        }
    }
}
