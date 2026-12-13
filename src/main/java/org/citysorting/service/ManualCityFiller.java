package org.citysorting.service;

import java.util.Scanner;
import java.util.stream.IntStream;
import org.citysorting.model.City;
import org.citysorting.model.MyCityList;
import org.citysorting.validation.CityValidator;

public class ManualCityFiller implements CityFiller {

    private final Scanner scanner;

    public ManualCityFiller(Scanner scanner) {
        this.scanner = scanner;
    }

    @Override
    public MyCityList fill(int length) {
        MyCityList cities = new MyCityList();
        IntStream.range(0, length).forEach(i -> {
            System.out.println("Город №" + (i + 1) + " из " + length);
            cities.add(readCity());
        });
        return cities;
    }

    private City readCity() {
        while (true) {
            try {
                System.out.print("Название: ");
                String name = scanner.nextLine().trim();
                System.out.print("Население: ");
                int population = Integer.parseInt(scanner.nextLine().trim());
                System.out.print("Год основания: ");
                int year = Integer.parseInt(scanner.nextLine().trim());
                CityValidator.validate(name, population, year);
                return City.builder().name(name).population(population).foundedYear(year).build();
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка валидации: " + e.getMessage() + ". Повторите ввод.");
            }
        }
    }

    @Override
    public String getFillType() {
        return "Ручной ввод";
    }
}
