package org.citysorting.input;

import java.util.Scanner;
import java.util.stream.IntStream;
import org.citysorting.collection.CustomArrayList;
import org.citysorting.model.City;
import org.citysorting.validation.CityValidator;

public class ManualDataInput implements DataInput {

    private final Scanner scanner;

    public ManualDataInput(Scanner scanner) {
        this.scanner = scanner;
    }

    @Override
    public CustomArrayList<City> fill(int length) {
        return IntStream.range(0, length)
                .mapToObj(i -> {
                    System.out.println("Город №" + (i + 1) + " из " + length);
                    return readCity();
                })
                .collect(CustomArrayList::new, CustomArrayList::add, CustomArrayList::addAll);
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
}