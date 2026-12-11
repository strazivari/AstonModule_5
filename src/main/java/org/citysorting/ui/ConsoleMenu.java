package org.citysorting.ui;

import org.citysorting.collection.CustomArrayList;
import org.citysorting.model.City;
import org.citysorting.output.FileOutputService;
import org.citysorting.search.ConcurrentCounter;
import org.citysorting.sorting.*;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.Scanner;

public class ConsoleMenu {
    static class CountResult{
        private final long numOfMatches;
        private final City city;
        public CountResult(long n, City c){
            this.numOfMatches=n;
            this.city=c;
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
    public void run(){
        while(true){
            boolean continueLoop=true;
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
            Scanner s=new Scanner(System.in);
            String choice=s.nextLine();
            try{
                int ch=Integer.parseInt(choice);
                switch(ch){
                    case 1:{
                        while(true){
                            boolean successfulInput=true;
                            System.out.println("Заполнение коллекции.");
                            System.out.println("Выберите способ заполнения:");
                            System.out.println("1. Вручную");
                            System.out.println("2. Случайно");
                            System.out.println("3. Из файла");
                            System.out.println("0. Назад");
                            System.out.print("Ваше действие: ");
                            String choice2=s.nextLine();
                            try{
                                int ch2=Integer.parseInt(choice2);
                                switch(ch2){
                                    case 1:{
                                        //ManualDataInput.какой-то метод
                                        //надо будет приструнить ручной ввод городов, если это не будет реализовано в MDI
                                        break;
                                    }
                                    case 2:{
                                        //RandomDataInput.какой-то метод
                                        break;
                                    }
                                    case 3:{
                                        //FileDataInput.какой-то метод
                                        //надо будет приструнить ручной ввод файла с городами, если это не будет реализовано в FDI
                                        break;
                                    }
                                    case 0: break;
                                    default:{
                                        System.err.println("Недопустимый вариант выбора!");
                                        System.err.println("Для продолжения нажмите Enter.");
                                        successfulInput=false;
                                        s.nextLine();
                                    }
                                }
                            } catch (NumberFormatException e) {
                                System.err.println("Недопустимый вариант выбора!");
                                System.err.println("Для продолжения нажмите Enter.");
                                successfulInput=false;
                                s.nextLine();
                            }
                            if(successfulInput) break;
                        }
                        break;
                    }
                    case 2:{
                        for(City c: collection){
                            // sout City.getname
                            // sout City.getpopulation
                            // sout City.getyear
                            // sout newline
                        }
                        System.err.println("Для продолжения нажмите Enter.");
                        s.nextLine();
                        break;
                    }
                    case 3:{
                        while(true){
                            boolean successfulInput=true;
                            System.out.println("Сортировка коллекции.");
                            System.out.println("Выберите способ сортировки:");
                            System.out.println("1. Обычный");
                            System.out.println("2. Сортировка городов с чётным населением");
                            System.out.println("0. Назад");
                            System.out.print("Ваше действие: ");
                            String choice2=s.nextLine();
                            SortContext context;
                            try{
                                int ch2=Integer.parseInt(choice2);
                                switch(ch2){
                                    case 1:{
                                        while(true){
                                            boolean successfulInput2=true;
                                            context=new SortContext(new DefaultSortStrategy());
                                            System.out.println("Выберите поле сортировки:");
                                            System.out.println("1. Название");
                                            System.out.println("2. Население");
                                            System.out.println("3. Год основания");
                                            System.out.println("0. Назад");
                                            System.out.print("Ваше действие: ");
                                            String choice3=s.nextLine();
                                            try {
                                                int ch3=Integer.parseInt(choice3);
                                                switch(ch3){
                                                    case 1:{
                                                        // context.sort(collection, Comparator.comparing(City::getName);
                                                        System.err.println("Отсортировано. Для продолжения нажмите Enter.");
                                                        s.nextLine();
                                                    }
                                                    case 2:{
                                                        // context.sort(collection, Comparator.comparing(City::getPopulation);
                                                        System.err.println("Отсортировано. Для продолжения нажмите Enter.");
                                                        s.nextLine();
                                                    }
                                                    case 3:{
                                                        // context.sort(collection, Comparator.comparing(City::getYear);
                                                        System.err.println("Отсортировано. Для продолжения нажмите Enter.");
                                                        s.nextLine();
                                                    }
                                                    case 0:{
                                                        successfulInput=false;
                                                        break;
                                                    }
                                                    default:{
                                                        System.err.println("Недопустимый вариант выбора!");
                                                        System.err.println("Для продолжения нажмите Enter.");
                                                        successfulInput2=false;
                                                        s.nextLine();
                                                    }
                                                }
                                            } catch (NumberFormatException e) {
                                                System.err.println("Недопустимый вариант выбора!");
                                                System.err.println("Для продолжения нажмите Enter.");
                                                successfulInput2=false;
                                                s.nextLine();
                                            }
                                            if(successfulInput2) break;
                                        }
                                        break;
                                    }
                                    case 2:{
                                        while(true){
                                            boolean successfulInput2=true;
                                            context=new SortContext(new EvenSortStrategy());
                                            System.out.println("Выберите поле сортировки:");
                                            System.out.println("1. Название");
                                            System.out.println("2. Население");
                                            System.out.println("3. Год основания");
                                            System.out.println("0. Назад");
                                            System.out.print("Ваше действие: ");
                                            String choice3=s.nextLine();
                                            try {
                                                int ch3=Integer.parseInt(choice3);
                                                switch(ch3){
                                                    case 1:{
                                                        // context.sort(collection, Comparator.comparing(City::getName);
                                                        System.err.println("Отсортировано. Для продолжения нажмите Enter.");
                                                        s.nextLine();
                                                    }
                                                    case 2:{
                                                        // context.sort(collection, Comparator.comparing(City::getPopulation);
                                                        System.err.println("Отсортировано. Для продолжения нажмите Enter.");
                                                        s.nextLine();
                                                    }
                                                    case 3:{
                                                        // context.sort(collection, Comparator.comparing(City::getYear);
                                                        System.err.println("Отсортировано. Для продолжения нажмите Enter.");
                                                        s.nextLine();
                                                    }
                                                    case 0:{
                                                        successfulInput=false;
                                                        break;
                                                    }
                                                    default:{
                                                        System.err.println("Недопустимый вариант выбора!");
                                                        System.err.println("Для продолжения нажмите Enter.");
                                                        successfulInput2=false;
                                                        s.nextLine();
                                                    }
                                                }
                                            } catch (NumberFormatException e) {
                                                System.err.println("Недопустимый вариант выбора!");
                                                System.err.println("Для продолжения нажмите Enter.");
                                                successfulInput2=false;
                                                s.nextLine();
                                            }
                                            if(successfulInput2) break;
                                        }
                                        break;
                                    }
                                    case 0: break;
                                    default:{
                                        System.err.println("Недопустимый вариант выбора!");
                                        System.err.println("Для продолжения нажмите Enter.");
                                        successfulInput=false;
                                        s.nextLine();
                                    }
                                }
                            } catch (NumberFormatException e) {
                                System.err.println("Недопустимый вариант выбора!");
                                System.err.println("Для продолжения нажмите Enter.");
                                successfulInput=false;
                                s.nextLine();
                            }
                            if(successfulInput) break;
                        }
                        break;
                    }
                    case 4:{
                        System.out.println("Введите данные о городе для поиска.");
                        System.out.print("Название: ");
                        String name=s.nextLine();
                        try{
                            System.out.print("Население: ");
                            int pop=Integer.parseInt(s.nextLine());
                            System.out.print("Год основания: ");
                            int year=Integer.parseInt(s.nextLine());
                            // City cityToSearch=new City(name,pop,year); - должно сработать идеально если Builder вызывается из конструктора, а CityValidator из Builder
                            ConcurrentCounter<City> cc=new ConcurrentCounter<>();
                            // long countMatches=cc.count(collection,cityToSearch);
                            // searchResult=new CountResult(countMatches,cityToSearch);
                            // sout Количество совпадений: countMatches
                            System.err.println("Для продолжения нажмите Enter.");
                            s.nextLine();
                        } catch (NumberFormatException e) {
                            System.err.println("Неправильно набрано число!");
                            System.err.println("Для продолжения нажмите Enter.");
                            s.nextLine();
                        } // ещё нужно будет дописать обработчик IllegalStateException от ConcurrentCounter - будет реализовано после реализации City и всех зависимых классов
                        break;
                    }
                    case 5:{
                        while(true){
                            boolean successfulInput=true;
                            System.out.println("Сохранение в файл.");
                            System.out.println("Выберите, что нужно сохранить:");
                            System.out.println("1. Коллекцию");
                            System.out.println("2. Результат поиска");
                            System.out.println("0. Назад");
                            System.out.print("Ваше действие: ");
                            String choice2=s.nextLine();
                            try{
                                int ch2=Integer.parseInt(choice2);
                                switch(ch2){
                                    case 1:{
                                        System.out.println("Введите путь до файла:");
                                        Path p=Path.of(s.nextLine());
                                        FileOutputService fos=new FileOutputService();
                                        try{
                                            fos.append(collection,p);
                                            System.err.println("Данные успехно сохранены.");
                                            System.err.println("Для продолжения нажмите Enter.");
                                            s.nextLine();
                                        } catch (IOException e) {
                                            System.err.println("Возникла ошибка записи в файл. Убедитесь, что путь прописан корректно, и есть доступ к директориям.");
                                            System.err.println("Для продолжения нажмите Enter.");
                                            successfulInput=false;
                                            s.nextLine();
                                        }
                                        break;
                                    }
                                    case 2:{
                                        System.out.println("Введите путь до файла:");
                                        Path p=Path.of(s.nextLine());
                                        FileOutputService fos=new FileOutputService();
                                        try{
                                            fos.appendCount(searchResult.getCity(), searchResult.getNumOfMatches(), p);
                                            System.err.println("Данные успехно сохранены.");
                                            System.err.println("Для продолжения нажмите Enter.");
                                            s.nextLine();
                                        } catch (IOException e) {
                                            System.err.println("Возникла ошибка записи в файл. Убедитесь, что путь прописан корректно, и есть доступ к директориям.");
                                            System.err.println("Для продолжения нажмите Enter.");
                                            successfulInput=false;
                                            s.nextLine();
                                        }
                                        break;
                                    }
                                    case 0: break;
                                    default:{
                                        System.err.println("Недопустимый вариант выбора!");
                                        System.err.println("Для продолжения нажмите Enter.");
                                        successfulInput=false;
                                        s.nextLine();
                                    }
                                }
                            } catch (NumberFormatException e) {
                                System.err.println("Недопустимый вариант выбора!");
                                System.err.println("Для продолжения нажмите Enter.");
                                successfulInput=false;
                                s.nextLine();
                            }
                            if(successfulInput) break;
                        }
                        break;
                    }
                    case 0:{
                        continueLoop=false;
                        break;
                    }
                    default:{
                        System.err.println("Недопустимый вариант выбора!");
                        System.err.println("Для продолжения нажмите Enter.");
                        s.nextLine();
                    }
                }
            } catch (NumberFormatException e) {
                System.err.println("Недопустимый вариант выбора!");
                System.err.println("Для продолжения нажмите Enter.");
                s.nextLine();
            }
            if(!continueLoop) break;
        }
    }
}
