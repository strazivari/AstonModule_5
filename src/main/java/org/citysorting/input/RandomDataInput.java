package org.citysorting.input;

import java.util.SplittableRandom;
import java.util.stream.Stream;
import org.citysorting.collection.CustomArrayList;
import org.citysorting.model.City;
import org.citysorting.validation.CityValidator;

public class RandomDataInput implements DataInput {

    private static final String[] NAMES = {
            "Москва", "Санкт-Петербург", "Казань", "Новосибирск", "Екатеринбург",
            "Самара", "Уфа", "Пермь", "Волгоград", "Красноярск"
    };
    private static final int MIN_POPULATION = 50_000;
    private static final int MAX_POPULATION = 1_500_000;
    private static final int MIN_YEAR = 862;
    private static final int MAX_YEAR = 2025;

    private final SplittableRandom random = new SplittableRandom();

    @Override
    public CustomArrayList<City> fill(int length) {
        return Stream.generate(() -> City.builder()
                        .name(NAMES[random.nextInt(NAMES.length)])
                        .population(random.nextInt(MIN_POPULATION, MAX_POPULATION))
                        .foundedYear(random.nextInt(MIN_YEAR, MAX_YEAR))
                        .build())
                .limit(length)
                .peek(city -> CityValidator.validate(city.getName(), city.getPopulation(), city.getFoundedYear()))
                .collect(CustomArrayList::new, CustomArrayList::add, CustomArrayList::addAll);
    }
}