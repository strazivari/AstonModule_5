package org.citysorting.sort;

import java.util.LinkedHashMap;
import java.util.Map;
import org.citysorting.model.City;

public final class SortContext {

    private static final Map<String, SortStrategy<City>> STRATEGIES = new LinkedHashMap<>();

    static {
        STRATEGIES.put("1", new InsertionSortStrategy<>());
        STRATEGIES.put("2", new MergeSortStrategy<>());
        STRATEGIES.put("3", new QuickSortStrategy<>());
    }

    private SortContext() {
    }

    public static void printAvailable() {
        System.out.println("Доступные алгоритмы сортировки:");
        STRATEGIES.forEach((key, value) -> System.out.println("  " + key + " - " + value.getName()));
    }

    public static SortStrategy<City> get(String key) {
        SortStrategy<City> strategy = STRATEGIES.get(key);
        if (strategy == null) {
            throw new IllegalArgumentException("Неизвестный алгоритм сортировки: " + key);
        }
        return strategy;
    }

    public static SortStrategy<City> defaultStrategy() {
        return STRATEGIES.get("1");
    }
}
