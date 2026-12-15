package org.citysorting.sorting;

import org.citysorting.collection.CustomArrayList;
import org.citysorting.model.City;

import java.util.Comparator;

public class EvenSortStrategy implements SortStrategy {
    @Override
    public void sort(CustomArrayList<City> cities, Comparator<City> comparator) {
        if (cities == null || comparator == null || cities.size() <= 1) {
            return;
        }

        CustomArrayList<City> copyCities = new CustomArrayList<>();

        for (int i = 0; i < cities.size(); i++) {
            if (cities.get(i).getPopulation() % 2 == 0) {
                copyCities.add(cities.get(i));
            }
        }
        SortingAlgorithm.selectionSort(copyCities, comparator);
        int copyIndex = 0;
        for (int i = 0; i < cities.size(); i++) {
            if (cities.get(i).getPopulation() % 2 == 0) {
                cities.set(i, copyCities.get(copyIndex));
                copyIndex++;
            }
        }
    }
}
