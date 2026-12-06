package org.citysorting.collection;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Objects;
import java.util.RandomAccess;

/**
 * Список на основе динамического массива. При заполнении массив расширяется.
 *
 * В City Sorting используется в  DataInput.read(size) для сбора
 * объектов City из потока. Другие модули могут работать с результатом
 * через интерфейс List<City>.
 *
 * <p>Поддерживает добавление в конец, чтение и замену по индексу.
 * Метод  set возвращает прежнее значение элемента.
 *
 *  <T> тип элементов списка
 */

public final class CustomArrayList<T> extends AbstractList<T> implements RandomAccess {

    private Object[] elements = new Object[8];
    private int size;

    @Override
    public boolean add(T element) {
        if (size == elements.length) {
            elements = Arrays.copyOf(elements, Math.addExact(size, size / 2));
        }
        elements[size++] = element;
        modCount++;
        return true;
    }

    @Override
    public T get(int index) {
        Objects.checkIndex(index, size);
        return elementAt(index);
    }

    @Override
    public T set (int index, T element) {
        Objects.checkIndex(index,size);
        T previous = elementAt(index);
        elements[index] = element;
        return previous;
    }

    @Override
    public int size() {return size;}

    @SuppressWarnings("unchecked")
    private T elementAt(int index) {return (T)  elements[index];}
}
