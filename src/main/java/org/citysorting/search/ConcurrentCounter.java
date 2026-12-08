package org.citysorting.search;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/**
 * Подсчитывает вхождения элемента в списке с помощью рабочих потоков.
 *
 * Из меню вызови new ConcurrentCounter<City>().count(cities, target).
 * Передай текущий список городов и город, который ввёл пользователь.
 * Для сравнения используется Objects.equals.
 *
 * Метод возвращает число совпадений типа long, включая 0,
 * если совпадений нет. Меню выводит число в консоль и сохраняет его вместе
 * с искомым городом для последующей записи в файл.
 *
 * <T> тип элементов списка
 */

public final class ConcurrentCounter<T> {
    public long count(List<T> data, T target) {
        Object[] elements = data.toArray();
        if (elements.length == 0) {
            return 0;
        }

        int availableProcessors = Runtime.getRuntime().availableProcessors();
        int workers = Math.min(elements.length, Math.max(2, availableProcessors));
        ExecutorService executor = Executors.newFixedThreadPool(workers);

        try {
            List<Future<Long>> results = new ArrayList<>(workers);
            for (int worker = 0; worker < workers; worker++) {
                int start = (int) ((long) worker * elements.length / workers);
                int end = (int) ((worker + 1L) * elements.length / workers);
                results.add(executor.submit(() -> countRange(elements, target, start, end)));
            }

            long total = 0;
            for (Future<Long> result : results) {
                total += result.get();
            }
            return total;
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Подсчет прерван.", exception);
        } catch (ExecutionException exception) {
            throw new IllegalStateException("Не удалось подсчитать вхождения.", exception.getCause());
        } finally {
            executor.shutdownNow();
        }
    }

    private long countRange(Object[] elements, T target, int start, int end) {
        long matches = 0;
        for (int index = start; index < end && !Thread.currentThread().isInterrupted(); index++) {
            if (Objects.equals(elements[index], target)) {
                matches++;
            }
        }
        return matches;
    }
}
