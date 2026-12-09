package org.citysorting.sorting;

import org.citysorting.collection.CustomArrayList;
import org.citysorting.model.City;

import java.util.Comparator;

public class DefaultSortStrategy implements SortStrategy {
    @Override
    public void sort(CustomArrayList<City> cities, Comparator<City> comparator) {

    }

    //Сортировать необходимо кастомные классы - класс должен иметь реализованный паттерн Builder.
    // Для вводимых данных (в тч из файла) должна производиться валидация данных.
    //Сортировка должна быть базово реализована по всем 3 полям.
    //дополнительно к основным сортировкам реализовать эти же алгоритмы сортировки таким образом,
    // что объекты классов будут сортироваться по какому-либо числовому полю:
    // объекты с четными значениями этого поля должны быть отсортированы в
    // натуральном порядке, а с нечетными – оставаться на исходных позициях.

}
