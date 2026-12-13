package org.citysorting.sort;

import java.util.Comparator;
import java.util.List;

public class QuickSortStrategy<T> implements SortStrategy<T> {

    @Override
    public String getName() {
        return "Быстрая сортировка";
    }

    @Override
    public void sort(List<T> list, Comparator<T> comparator) {
        if (list.size() > 1) {
            quickSort(list, 0, list.size() - 1, comparator);
        }
    }

    private void quickSort(List<T> list, int low, int high, Comparator<T> comparator) {
        if (low >= high) {
            return;
        }
        int pivotIndex = partition(list, low, high, comparator);
        quickSort(list, low, pivotIndex - 1, comparator);
        quickSort(list, pivotIndex + 1, high, comparator);
    }

    private int partition(List<T> list, int low, int high, Comparator<T> comparator) {
        int mid = low + (high - low) / 2;
        swap(list, mid, high);
        T pivot = list.get(high);
        int i = low;
        for (int j = low; j < high; j++) {
            if (comparator.compare(list.get(j), pivot) < 0) {
                swap(list, i, j);
                i++;
            }
        }
        swap(list, i, high);
        return i;
    }

    private void swap(List<T> list, int a, int b) {
        T tmp = list.get(a);
        list.set(a, list.get(b));
        list.set(b, tmp);
    }
}
