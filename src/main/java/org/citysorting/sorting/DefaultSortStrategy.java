package org.citysorting.sorting;

import org.citysorting.collection.CustomArrayList;
import org.citysorting.model.City;

import java.util.Comparator;

public class DefaultSortStrategy implements SortStrategy {
    @Override
    public void sort(CustomArrayList<City> cities, Comparator<City> comparator) {
        SortingAlgorithm.selectionSort(cities, comparator);
    }
}
