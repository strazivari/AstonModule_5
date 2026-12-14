package org.citysorting.input;

import org.citysorting.collection.CustomArrayList;
import org.citysorting.model.City;

// Общий интерфейс всех способов заполнения коллекции.
// Принимает количество городов, которое указал пользователь,
// и возвращает готовую CustomArrayList<City> (это List<City>).
// Каждый способ заполнения собирает коллекцию через Stream API.

public interface DataInput {

    CustomArrayList<City> fill(int length);
}