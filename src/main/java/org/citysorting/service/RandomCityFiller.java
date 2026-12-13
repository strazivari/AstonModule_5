package org.citysorting.service;

import java.util.SplittableRandom;
import java.util.stream.Stream;
import org.citysorting.model.City;
import org.citysorting.model.MyCityList;

public class RandomCityFiller implements CityFiller {

    private static final String[] NAMES = {
            "Москва", "Санкт-Петербург", "Казань", "Новосибирск", "Екатеринбург",
            "Самара", "Уфа", "Пермь", "Волгоград", "Красноярск"
    };
    private static final int MIN_POPULATION = 50_000;
    private static final int MAX_POPULATION = 13_000_000;
    private static final int MIN_YEAR = 862;
    private static final int MAX_YEAR = 2025;

    private final SplittableRandom random = new SplittableRandom();

    @Override
    public MyCityList fill(int length) {
        return Stream.generate(() -> City.builder()
                        .name(NAMES[random.nextInt(NAMES.length)])
                        .population(random.nextInt(MIN_POPULATION, MAX_POPULATION))
                        .foundedYear(random.nextInt(MIN_YEAR, MAX_YEAR))
                        .build())
                .limit(length)
                .collect(MyCityList::new, MyCityList::add, MyCityList::addAll);
    }

    @Override
    public String getFillType() {
        return "Случайное заполнение";
    }
}
