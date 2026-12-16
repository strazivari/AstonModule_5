package org.citysorting.input;

import org.citysorting.collection.CustomArrayList;
import org.citysorting.model.City;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;
import java.util.SplittableRandom;
import java.util.random.RandomGenerator;
import java.util.stream.Stream;

public final class RandomDataInput implements DataInput {
    private static final Path CATALOG = Path.of("src/main/java/resources/cities.csv");

    private final RandomGenerator random;

    public RandomDataInput() {
        this(new SplittableRandom());
    }

    // В тесте можно задать генератор с известной последовательностью индексов.
    RandomDataInput(RandomGenerator random) {
        this.random = Objects.requireNonNull(random);
    }

    @Override
    public CustomArrayList<City> fill(int length) {
        try {
            CustomArrayList<City> catalog = readCatalog();
            CustomArrayList<City> collection = new CustomArrayList<>();
            // Берём целый неизменяемый City. Запись остаётся доступной для следующего выбора.
            return Stream.generate(
                            () -> catalog.get(random.nextInt(catalog.size()))
                    )
                    .limit(length)
                    .collect(
                            CustomArrayList::new,
                            CustomArrayList::add,
                            CustomArrayList::addAll
                    );
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private CustomArrayList<City> readCatalog() throws IOException {
        if (!Files.isRegularFile(CATALOG)) {
            throw new IOException("Справочник cities.csv не найден в папке проекта");
        }
        try (BufferedReader reader = Files.newBufferedReader(CATALOG, StandardCharsets.UTF_8)) {
            CustomArrayList<City> catalog = CityParser.parseLines(reader.lines())
                    .collect(CustomArrayList::new, CustomArrayList::add, CustomArrayList::addAll);
            if (catalog.isEmpty()) {
                throw new IOException("Справочник городов пуст");
            }
            return catalog;
        } catch (UncheckedIOException e) {
            throw new IOException("Ошибка чтения cities.csv. " + e.getCause().getMessage(), e.getCause());
        }
    }
}
