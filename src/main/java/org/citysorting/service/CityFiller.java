package org.citysorting.service;

import org.citysorting.model.MyCityList;

public interface CityFiller {

    MyCityList fill(int length);

    String getFillType();
}
