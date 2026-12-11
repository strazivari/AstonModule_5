package org.citysorting.sorting;

import org.citysorting.collection.CustomArrayList;
import org.citysorting.model.City;

import java.util.Comparator;

public class SortContext {

    private SortStrategy strategy;

    public SortContext(SortStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(SortStrategy strategy) {
        this.strategy = strategy;
    }

    public void sort(CustomArrayList<City> cities, Comparator<City> comparator) {
        if (strategy != null) {
            strategy.sort(cities, comparator);
        }
    }
}
