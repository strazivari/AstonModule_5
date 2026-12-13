package org.citysorting.model;

import java.util.AbstractList;
import java.util.Arrays;

public class MyCityList extends AbstractList<City> {

    private City[] elements;
    private int size;

    public MyCityList() {
        this.elements = new City[10];
        this.size = 0;
    }

    @Override
    public City get(int index) {
        checkIndex(index);
        return elements[index];
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public City set(int index, City city) {
        checkIndex(index);
        City old = elements[index];
        elements[index] = city;
        return old;
    }

    @Override
    public void add(int index, City city) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Индекс вне границ: " + index);
        }
        if (size == elements.length) {
            elements = Arrays.copyOf(elements, elements.length * 2);
        }
        System.arraycopy(elements, index, elements, index + 1, size - index);
        elements[index] = city;
        size++;
    }

    @Override
    public City remove(int index) {
        checkIndex(index);
        City removed = elements[index];
        System.arraycopy(elements, index + 1, elements, index, size - index - 1);
        elements[--size] = null;
        return removed;
    }

    public boolean addAll(MyCityList other) {
        for (City city : other) {
            add(city);
        }
        return true;
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Индекс вне границ: " + index);
        }
    }
}
