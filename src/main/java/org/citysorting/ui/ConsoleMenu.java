package org.citysorting.ui;

import org.citysorting.collection.CustomArrayList;
import org.citysorting.input.DataInput;
import org.citysorting.input.FileDataInput;
import org.citysorting.input.ManualDataInput;
import org.citysorting.input.RandomDataInput;
import org.citysorting.model.City;
import org.citysorting.output.FileOutputService;
import org.citysorting.search.ConcurrentCounter;
import org.citysorting.sorting.*;
import org.citysorting.validation.CityValidator;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.Scanner;

public class ConsoleMenu {
    public ConsoleMenu() {
        this.collection = new CustomArrayList<>();
    }

    static class CountResult {
        private final long numOfMatches;
        private final City city;

        public CountResult(long n, City c) {
            this.numOfMatches = n;
            this.city = c;
        }

        public long getNumOfMatches() {
            return numOfMatches;
        }

        public City getCity() {
            return city;
        }
    }

    CountResult searchResult;
    CustomArrayList<City> collection;

    /**
     * Заполняет коллекцию и перехватывает ошибки файлов и ввода, чтобы приложение не падало.
     */
    private boolean fillCollection(Scanner s, DataInput input, int n) {
        try {
            collection = input.fill(n);
            System.out.println("Готово. Для продолжения нажмите Enter.");
            s.nextLine();
            return true;
        } catch (UncheckedIOException | IllegalArgumentException e) {
            System.out.println("Не удалось заполнить коллекцию: " + e.getMessage());
            System.out.println("Для продолжения нажмите Enter.");
            s.nextLine();
            return false;
        }
    }

    public void run() {
        while (true) {
            boolean continueLoop = true;
            System.out.println("Коллекции с городами. Главное меню");
            System.out.println();
            System.out.println("Выберите действие:");
            System.out.println("1. Заполнить коллекцию городами");
            System.out.println("2. Показать коллекцию");
            System.out.println("3. Отсортировать коллекцию");
            System.out.println("4. Подсчитать число вхождений города в коллекции");
            System.out.println("5. Сохранить данные в файл");
            System.out.println("0. Выход");
            System.out.print("Ваше действие: ");
            Scanner s = new Scanner(System.in);
            String choice = s.nextLine();
            try {
                int ch = Integer.parseInt(choice);
                switch (ch) {
                    case 1: {
                        while (true) {
                            boolean successfulInput = true;
                            System.out.println("Заполнение коллекции.");
                            System.out.println("Выберите способ заполнения:");
                            System.out.println("1. Вручную");
                            System.out.println("2. Случайно");
                            System.out.println("3. Из файла");
                            System.out.println("0. Назад");
                            System.out.print("Ваше действие: ");
                            String choice2 = s.nextLine();
                            try {
                                int ch2 = Integer.parseInt(choice2);
                                switch (ch2) {
                                    case 1: {
                                        while (true) {
                                            boolean successfulInput2 = true;
                                            System.out.print("Сколько городов вам нужно? ");
                                            String choice3 = s.nextLine();
                                            try {
                                                int n = Integer.parseInt(choice3);
                                                if (n < 1) {
                                                    System.out.println("Вы ввели недопустимое число! Для продолжения нажмите Enter.");
                                                    successfulInput2 = false;
                                                    s.nextLine();
                                                } else if (!fillCollection(s, new ManualDataInput(s), n)) {
                                                    successfulInput2 = false;
                                                }
                                            } catch (NumberFormatException nfe) {
                                                System.out.println("Вы ввели не число! Для продолжения нажмите Enter.");
                                                successfulInput2 = false;
                                                s.nextLine();
                                            }
                                            if (successfulInput2) break;
                                        }
                                        break;
                                    }
                                    case 2: {
                                        while (true) {
                                            boolean successfulInput2 = true;
                                            System.out.print("Сколько городов вам нужно? ");
                                            String choice3 = s.nextLine();
                                            try {
                                                int n = Integer.parseInt(choice3);
                                                if (n < 1) {
                                                    System.out.println("Вы ввели недопустимое число! Для продолжения нажмите Enter.");
                                                    successfulInput2 = false;
                                                    s.nextLine();
                                                } else if (!fillCollection(s, new RandomDataInput(), n)) {
                                                    successfulInput2 = false;
                                                }
                                            } catch (NumberFormatException nfe) {
                                                System.out.println("Вы ввели не число! Для продолжения нажмите Enter.");
                                                successfulInput2 = false;
                                                s.nextLine();
                                            }
                                            if (successfulInput2) break;
                                        }
                                        break;
                                    }
                                    case 3: {
                                        while (true) {
                                            boolean successfulInput2 = true;
                                            System.out.print("Сколько городов вам нужно? ");
                                            String choice3 = s.nextLine();
                                            try {
                                                int n = Integer.parseInt(choice3);
                                                if (n < 1) {
                                                    System.out.println("Вы ввели недопустимое число! Для продолжения нажмите Enter.");
                                                    successfulInput2 = false;
                                                    s.nextLine();
                                                } else if (!fillCollection(s, new FileDataInput(s), n)) {
                                                    successfulInput2 = false;
                                                }
                                            } catch (NumberFormatException nfe) {
                                                System.out.println("Вы ввели не число! Для продолжения нажмите Enter.");
                                                successfulInput2 = false;
                                                s.nextLine();
                                            }
                                            if (successfulInput2) break;
                                        }
                                        break;
                                    }
                                    case 0:
                                        break;
                                    default: {
                                        System.err.println("Недопустимый вариант выбора!");
                                        System.err.println("Для продолжения нажмите Enter.");
                                        successfulInput = false;
                                        s.nextLine();
                                    }
                                }
                            } catch (NumberFormatException e) {
                                System.err.println("Недопустимый вариант выбора!");
                                System.err.println("Для продолжения нажмите Enter.");
                                successfulInput = false;
                                s.nextLine();
                            }
                            if (successfulInput) break;
                        }
                        break;
                    }
                    case 2: {
                        int counter = 1;
                        if (collection.isEmpty()) {
                            System.err.println("Список городов пуст! Для продолжения нажмите Enter.");
                            s.nextLine();
                            break;
                        }
                        for (City c : collection) {
                            System.out.println(counter + ". " + c.getName() + ", население " + c.getPopulation() + " чел., основан в " + c.getFoundedYear() + " г.");
                            counter++;
                        }
                        System.out.println("Для продолжения нажмите Enter.");
                        s.nextLine();
                        break;
                    }
                    case 3: {
                        if (collection.isEmpty()) {
                            System.err.println("Список городов пуст! Для продолжения нажмите Enter.");
                            s.nextLine();
                            break;
                        }
                        while (true) {
                            boolean successfulInput = true;
                            System.out.println("Сортировка коллекции.");
                            System.out.println("Выберите способ сортировки:");
                            System.out.println("1. Обычный");
                            System.out.println("2. Сортировка городов с чётным населением");
                            System.out.println("0. Назад");
                            System.out.print("Ваше действие: ");
                            String choice2 = s.nextLine();
                            SortContext context;
                            try {
                                int ch2 = Integer.parseInt(choice2);
                                switch (ch2) {
                                    case 1: {
                                        while (true) {
                                            boolean successfulInput2 = true;
                                            context = new SortContext(new DefaultSortStrategy());
                                            System.out.println("Выберите поле сортировки:");
                                            System.out.println("1. Название");
                                            System.out.println("2. Население");
                                            System.out.println("3. Год основания");
                                            System.out.println("0. Назад");
                                            System.out.print("Ваше действие: ");
                                            String choice3 = s.nextLine();
                                            try {
                                                int ch3 = Integer.parseInt(choice3);
                                                switch (ch3) {
                                                    case 1: {
                                                        context.sort(collection, Comparator.comparing(City::getName));
                                                        System.out.println("Отсортировано. Для продолжения нажмите Enter.");
                                                        s.nextLine();
                                                        break;
                                                    }
                                                    case 2: {
                                                        context.sort(collection, Comparator.comparing(City::getPopulation));
                                                        System.out.println("Отсортировано. Для продолжения нажмите Enter.");
                                                        s.nextLine();
                                                        break;
                                                    }
                                                    case 3: {
                                                        context.sort(collection, Comparator.comparing(City::getFoundedYear));
                                                        System.out.println("Отсортировано. Для продолжения нажмите Enter.");
                                                        s.nextLine();
                                                        break;
                                                    }
                                                    case 0: {
                                                        successfulInput = false;
                                                        break;
                                                    }
                                                    default: {
                                                        System.err.println("Недопустимый вариант выбора!");
                                                        System.err.println("Для продолжения нажмите Enter.");
                                                        successfulInput2 = false;
                                                        s.nextLine();
                                                    }
                                                }
                                            } catch (NumberFormatException e) {
                                                System.err.println("Недопустимый вариант выбора!");
                                                System.err.println("Для продолжения нажмите Enter.");
                                                successfulInput2 = false;
                                                s.nextLine();
                                            }
                                            if (successfulInput2) break;
                                        }
                                        break;
                                    }
                                    case 2: {
                                        while (true) {
                                            boolean successfulInput2 = true;
                                            context = new SortContext(new EvenSortStrategy());
                                            System.out.println("Выберите поле сортировки:");
                                            System.out.println("1. Название");
                                            System.out.println("2. Население");
                                            System.out.println("3. Год основания");
                                            System.out.println("0. Назад");
                                            System.out.print("Ваше действие: ");
                                            String choice3 = s.nextLine();
                                            try {
                                                int ch3 = Integer.parseInt(choice3);
                                                switch (ch3) {
                                                    case 1: {
                                                        context.sort(collection, Comparator.comparing(City::getName));
                                                        System.out.println("Отсортировано. Для продолжения нажмите Enter.");
                                                        s.nextLine();
                                                        break;
                                                    }
                                                    case 2: {
                                                        context.sort(collection, Comparator.comparing(City::getPopulation));
                                                        System.out.println("Отсортировано. Для продолжения нажмите Enter.");
                                                        s.nextLine();
                                                        break;
                                                    }
                                                    case 3: {
                                                        context.sort(collection, Comparator.comparing(City::getFoundedYear));
                                                        System.out.println("Отсортировано. Для продолжения нажмите Enter.");
                                                        s.nextLine();
                                                        break;
                                                    }
                                                    case 0: {
                                                        successfulInput = false;
                                                        break;
                                                    }
                                                    default: {
                                                        System.err.println("Недопустимый вариант выбора!");
                                                        System.err.println("Для продолжения нажмите Enter.");
                                                        successfulInput2 = false;
                                                        s.nextLine();
                                                    }
                                                }
                                            } catch (NumberFormatException e) {
                                                System.err.println("Недопустимый вариант выбора!");
                                                System.err.println("Для продолжения нажмите Enter.");
                                                successfulInput2 = false;
                                                s.nextLine();
                                            }
                                            if (successfulInput2) break;
                                        }
                                        break;
                                    }
                                    case 0:
                                        break;
                                    default: {
                                        System.err.println("Недопустимый вариант выбора!");
                                        System.err.println("Для продолжения нажмите Enter.");
                                        successfulInput = false;
                                        s.nextLine();
                                    }
                                }
                            } catch (NumberFormatException e) {
                                System.err.println("Недопустимый вариант выбора!");
                                System.err.println("Для продолжения нажмите Enter.");
                                successfulInput = false;
                                s.nextLine();
                            }
                            if (successfulInput) break;
                        }
                        break;
                    }
                    case 4: {
                        if (collection.isEmpty()) {
                            System.err.println("Список городов пуст! Для продолжения нажмите Enter.");
                            s.nextLine();
                            break;
                        }
                        System.out.println("Введите данные о городе для поиска.");
                        System.out.print("Название: ");
                        String name = s.nextLine();
                        try {
                            System.out.print("Население: ");
                            int pop = Integer.parseInt(s.nextLine());
                            System.out.print("Год основания: ");
                            int year = Integer.parseInt(s.nextLine());
                            CityValidator.validate(name, pop, year);
                            City cityToSearch = City.builder().name(name).population(pop).foundedYear(year).build();
                            ConcurrentCounter<City> cc = new ConcurrentCounter<>();
                            long countMatches = cc.count(collection, cityToSearch);
                            searchResult = new CountResult(countMatches, cityToSearch);
                            System.out.println("Количество совпадений: " + countMatches);
                            System.out.println("Для продолжения нажмите Enter.");
                            s.nextLine();
                        } catch (NumberFormatException e) {
                            System.err.println("Неправильно набрано число!");
                            System.err.println("Для продолжения нажмите Enter.");
                            s.nextLine();
                        } catch (IllegalArgumentException iae) {
                            System.err.println("Неправильно набран город! " + iae.getMessage());
                            System.err.println("Для продолжения нажмите Enter.");
                            s.nextLine();
                        } catch (IllegalStateException ise) {
                            System.err.println("Сбой подсчёта совпадений. Ошибка: " + ise.getMessage());
                            System.err.println("Для продолжения нажмите Enter.");
                            s.nextLine();
                        }
                        break;
                    }
                    case 5: {
                        if (collection.isEmpty()) {
                            System.err.println("Список городов пуст! Для продолжения нажмите Enter.");
                            s.nextLine();
                            break;
                        }
                        while (true) {
                            boolean successfulInput = true;
                            System.out.println("Сохранение в файл.");
                            System.out.println("Выберите, что нужно сохранить:");
                            System.out.println("1. Коллекцию");
                            System.out.println("2. Результат поиска");
                            System.out.println("0. Назад");
                            System.out.print("Ваше действие: ");
                            String choice2 = s.nextLine();
                            try {
                                int ch2 = Integer.parseInt(choice2);
                                switch (ch2) {
                                    case 1: {
                                        System.out.println("Введите путь до файла:");
                                        Path p = Path.of(s.nextLine());
                                        FileOutputService fos = new FileOutputService();
                                        try {
                                            fos.append(collection, p);
                                            System.out.println("Данные успешно сохранены.");
                                            System.out.println("Для продолжения нажмите Enter.");
                                            s.nextLine();
                                        } catch (IOException e) {
                                            System.err.println("Возникла ошибка записи в файл. Убедитесь, что путь прописан корректно, и есть доступ к директориям.");
                                            System.err.println("Для продолжения нажмите Enter.");
                                            successfulInput = false;
                                            s.nextLine();
                                        }
                                        break;
                                    }
                                    case 2: {
                                        if (searchResult == null) {
                                            System.err.println("Поищите какой-нибудь город!");
                                            System.err.println("Для продолжения нажмите Enter.");
                                            successfulInput = false;
                                            s.nextLine();
                                            break;
                                        }
                                        System.out.println("Введите путь до файла:");
                                        Path p = Path.of(s.nextLine());
                                        FileOutputService fos = new FileOutputService();
                                        try {
                                            fos.appendCount(searchResult.getCity(), searchResult.getNumOfMatches(), p);
                                            System.out.println("Данные успешно сохранены.");
                                            System.out.println("Для продолжения нажмите Enter.");
                                            s.nextLine();
                                        } catch (IOException e) {
                                            System.err.println("Возникла ошибка записи в файл. Убедитесь, что путь прописан корректно, и есть доступ к директориям.");
                                            System.err.println("Для продолжения нажмите Enter.");
                                            successfulInput = false;
                                            s.nextLine();
                                        }
                                        break;
                                    }
                                    case 0:
                                        break;
                                    default: {
                                        System.err.println("Недопустимый вариант выбора!");
                                        System.err.println("Для продолжения нажмите Enter.");
                                        successfulInput = false;
                                        s.nextLine();
                                    }
                                }
                            } catch (NumberFormatException e) {
                                System.err.println("Недопустимый вариант выбора!");
                                System.err.println("Для продолжения нажмите Enter.");
                                successfulInput = false;
                                s.nextLine();
                            }
                            if (successfulInput) break;
                        }
                        break;
                    }
                    case 0: {
                        continueLoop = false;
                        break;
                    }
                    default: {
                        System.err.println("Недопустимый вариант выбора!");
                        System.err.println("Для продолжения нажмите Enter.");
                        s.nextLine();
                    }
                }
            } catch (NumberFormatException e) {
                System.err.println("Недопустимый вариант выбора!");
                System.err.println("Для продолжения нажмите Enter.");
                s.nextLine();
            } catch (RuntimeException e) {
                // Страховка: любая непредвиденная ошибка не должна аварийно завершать приложение.
                System.err.println("Произошла ошибка: " + e.getMessage());
                System.err.println("Для продолжения нажмите Enter.");
                s.nextLine();
            }
            if (!continueLoop) break;
        }
    }
}
