package org.citysorting.sorting;

import org.citysorting.collection.CustomArrayList;
import org.citysorting.model.City;

import java.util.Comparator;

public interface SortStrategy {

    void sort(CustomArrayList<City> cities, Comparator<City> comparator);
}
