package org.citysorting.input;

import org.citysorting.collection.CustomArrayList;
import org.citysorting.model.City;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.SplittableRandom;
import java.util.random.RandomGenerator;
import java.util.stream.Stream;

public final class RandomDataInput implements DataInput {
    private final RandomGenerator random;

    public RandomDataInput() {
        this(new SplittableRandom());
    }

    // В тесте можно задать генератор с известной последовательностью индексов.
    RandomDataInput(RandomGenerator random) {
        this.random = Objects.requireNonNull(random);
    }

    @id86240433 (@Override)
    public Stream<City> createStream() throws IOException {
        InputStream resource = RandomDataInput.class.getResourceAsStream("/cities.csv");
        if (resource == null) {
            throw new IOException("Справочник cities.csv отсутствует в ресурсах приложения");
        }
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(resource, StandardCharsets.UTF_8.newDecoder()))) {
            return sample(reader.lines());
        } catch (UncheckedIOException e) {
            throw new IOException("Ошибка чтения cities.csv. " + e.getCause().getMessage(), e.getCause());
        }
    }

    Stream<City> sample(Stream<String> lines) throws IOException {
        CustomArrayList<City> catalog = CityParser.parseLines(lines)
                .collect(CustomArrayList::new, CustomArrayList::add, CustomArrayList::addAll);
        if (catalog.isEmpty()) {
            throw new IOException("Справочник городов пуст");
        }
        // Берём целый неизменяемый City. Запись остаётся доступной для следующего выбора.
        return Stream.generate(() -> catalog.get(random.nextInt(catalog.size())));
    }
}


