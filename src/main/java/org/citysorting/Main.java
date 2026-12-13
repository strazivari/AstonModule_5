package org.citysorting;

import java.util.Comparator;
import java.util.Scanner;
import org.citysorting.model.City;
import org.citysorting.model.MyCityList;
import org.citysorting.service.CityFileWriter;
import org.citysorting.service.EvenOddSortService;
import org.citysorting.service.FileCityFiller;
import org.citysorting.service.ManualCityFiller;
import org.citysorting.service.ParallelCounter;
import org.citysorting.service.RandomCityFiller;
import org.citysorting.sort.SortContext;
import org.citysorting.sort.SortStrategy;
import org.citysorting.validation.CityValidator;

public class Main {

    private static final Scanner SCANNER = new Scanner(System.in);
    private static final CityFileWriter FILE_WRITER = new CityFileWriter("output/sorted_cities.txt");

    private static MyCityList cities = new MyCityList();
    private static SortStrategy<City> strategy = SortContext.defaultStrategy();

    public static void main(String[] args) {
        System.out.println("=== Сортировка городов (паттерн Стратегия) ===");
        boolean running = true;
        while (running) {
            printMenu();
            try {
                running = handle(SCANNER.nextLine().trim());
            } catch (Exception e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
        System.out.println("Программа завершена. До встречи!");
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("1 - Заполнить данные (файл / рандом / вручную)");
        System.out.println("2 - Выбрать алгоритм сортировки");
        System.out.println("3 - Отсортировать по полю");
        System.out.println("4 - Сортировка чётных населений (доп 1)");
        System.out.println("5 - Записать результат в файл (доп 2)");
        System.out.println("6 - Подсчитать вхождения города (доп 4)");
        System.out.println("0 - Выход");
        System.out.print("Ваш выбор: ");
    }

    private static boolean handle(String choice) throws Exception {
        switch (choice) {
            case "1" -> fillData();
            case "2" -> chooseStrategy();
            case "3" -> sortList();
            case "4" -> evenOddSort();
            case "5" -> FILE_WRITER.append(cities);
            case "6" -> countOccurrences();
            case "0" -> {
                return false;
            }
            default -> System.out.println("Неизвестный пункт меню: " + choice);
        }
        return true;
    }

    private static void fillData() {
        System.out.println("Как заполнить данные?");
        System.out.println("1 - из файла, 2 - рандомно, 3 - вручную");
        String type = SCANNER.nextLine().trim();

        int length = readLength();
        cities = switch (type) {
            case "1" -> new FileCityFiller(SCANNER).fill(length);
            case "2" -> new RandomCityFiller().fill(length);
            case "3" -> new ManualCityFiller(SCANNER).fill(length);
            default -> throw new IllegalArgumentException("Неизвестный способ заполнения: " + type);
        };
        System.out.println("Загружено городов: " + cities.size());
        cities.forEach(System.out::println);
    }

    private static int readLength() {
        System.out.print("Введите длину массива данных: ");
        int length = Integer.parseInt(SCANNER.nextLine().trim());
        if (length <= 0) {
            throw new IllegalArgumentException("Длина должна быть положительным числом");
        }
        return length;
    }

    private static void chooseStrategy() {
        SortContext.printAvailable();
        System.out.print("Выберите алгоритм: ");
        strategy = SortContext.get(SCANNER.nextLine().trim());
        System.out.println("Выбран алгоритм: " + strategy.getName());
    }

    private static void sortList() {
        if (cities.isEmpty()) {
            System.out.println("Сначала заполните данные (пункт 1).");
            return;
        }
        System.out.println("По какому полю сортировать?");
        System.out.println("1 - название, 2 - население, 3 - год основания");
        String field = SCANNER.nextLine().trim();
        Comparator<City> comparator = switch (field) {
            case "1" -> Comparator.comparing(City::getName);
            case "2" -> Comparator.comparingInt(City::getPopulation);
            case "3" -> Comparator.comparingInt(City::getFoundedYear);
            default -> throw new IllegalArgumentException("Неизвестное поле: " + field);
        };
        strategy.sort(cities, comparator);
        System.out.println("Отсортировано алгоритмом " + strategy.getName() + ":");
        cities.forEach(System.out::println);
    }

    private static void evenOddSort() {
        if (cities.isEmpty()) {
            System.out.println("Сначала заполните данные (пункт 1).");
            return;
        }
        EvenOddSortService.sortEvenPopulation(cities);
        System.out.println("Чётные значения населения отсортированы, нечётные остались на местах:");
        cities.forEach(System.out::println);
    }

    private static void countOccurrences() throws Exception {
        if (cities.isEmpty()) {
            System.out.println("Сначала заполните данные (пункт 1).");
            return;
        }
        System.out.println("Введите город для подсчёта вхождений:");
        System.out.print("Название: ");
        String name = SCANNER.nextLine().trim();
        System.out.print("Население: ");
        int population = Integer.parseInt(SCANNER.nextLine().trim());
        System.out.print("Год основания: ");
        int year = Integer.parseInt(SCANNER.nextLine().trim());
        CityValidator.validate(name, population, year);

        City target = City.builder().name(name).population(population).foundedYear(year).build();
        int count = ParallelCounter.count(cities, target);
        System.out.println("Город " + target + " встречается " + count + " раз(а).");
    }
}
