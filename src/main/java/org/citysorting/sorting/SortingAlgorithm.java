package org.citysorting.sorting;

import org.citysorting.collection.CustomArrayList;
import org.citysorting.model.City;

import java.util.Comparator;

public class SortingAlgorithm {

    //Сортировать необходимо кастомные классы - класс должен иметь реализованный паттерн Builder.
    // Для вводимых данных (в тч из файла) должна производиться валидация данных.
    //Сортировка должна быть базово реализована по всем 3 полям.
    //дополнительно к основным сортировкам реализовать эти же алгоритмы сортировки таким образом,
    // что объекты классов будут сортироваться по какому-либо числовому полю:
    // объекты с четными значениями этого поля должны быть отсортированы в
    // натуральном порядке, а с нечетными – оставаться на исходных позициях.
    private SortingAlgorithm() {}; //приватный конструктор чтобы не создавали объект, класс нужен только для алгоритма сортировки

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
