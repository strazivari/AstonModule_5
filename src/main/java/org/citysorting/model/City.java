package org.citysorting.model;

import java.util.Objects;

public class City {

    private final String name;
    private final int population;
    private final int foundedYear;

    private City(Builder builder) {
        this.name = builder.name;
        this.population = builder.population;
        this.foundedYear = builder.foundedYear;
    }

    public String getName() {
        return name;
    }

    public int getPopulation() {
        return population;
    }

    public int getFoundedYear() {
        return foundedYear;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private String name;
        private int population;
        private int foundedYear;

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder population(int population) {
            this.population = population;
            return this;
        }

        public Builder foundedYear(int foundedYear) {
            this.foundedYear = foundedYear;
            return this;
        }

        public City build() {
            return new City(this);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof City city)) {
            return false;
        }
        return population == city.population
                && foundedYear == city.foundedYear
                && Objects.equals(name, city.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, population, foundedYear);
    }

    @Override
    public String toString() {
        return String.format("Город{название='%s', население=%d, год основания=%d}",
                name, population, foundedYear);
    }
}
