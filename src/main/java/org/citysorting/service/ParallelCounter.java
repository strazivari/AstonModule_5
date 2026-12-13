package org.citysorting.service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import org.citysorting.model.City;

public final class ParallelCounter {

    private ParallelCounter() {
    }

    public static int count(List<City> cities, City target)
            throws InterruptedException, ExecutionException {
        if (cities.isEmpty()) {
            return 0;
        }
        int threads = Math.min(Runtime.getRuntime().availableProcessors(), cities.size());
        int chunkSize = (int) Math.ceil((double) cities.size() / threads);

        List<Callable<Integer>> tasks = new ArrayList<>();
        for (int start = 0; start < cities.size(); start += chunkSize) {
            int from = start;
            int to = Math.min(start + chunkSize, cities.size());
            tasks.add(() -> {
                int count = 0;
                for (int i = from; i < to; i++) {
                    if (cities.get(i).equals(target)) {
                        count++;
                    }
                }
                return count;
            });
        }

        ExecutorService executor = Executors.newFixedThreadPool(threads);
        try {
            int total = 0;
            for (Future<Integer> future : executor.invokeAll(tasks)) {
                total += future.get();
            }
            return total;
        } finally {
            executor.shutdown();
        }
    }
}
