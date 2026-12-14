package org.citysorting.model;

import org.citysorting.validation.CityValidator;

import java.util.Objects;

public final class City {
    private final String name;
    private final int population;
    private final int foundedYear;

    private City(String name, int population, int foundedYear) {
        this.name = name;
        this.population = population;
        this.foundedYear = foundedYear;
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

    /** Совместимость с названием метода из CONTRACT.md. */
    public int getFoundationYear() {
        return foundedYear;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private String name;
        // null означает, что поле пропущено. Явно переданный ноль допустим.
        private Integer population;
        private Integer foundedYear;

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

        public Builder foundationYear(int year) {
            return foundedYear(year);
        }

        public City build() {
            if (population == null) {
                throw new IllegalArgumentException("Не указано население");
            }
            if (foundedYear == null) {
                throw new IllegalArgumentException("Не указан год основания");
            }
            CityValidator.validate(name, population, foundedYear);
            return new City(name.strip(), population, foundedYear);
        }
    }

    @id86240433 (@Override)
    public boolean equals(Object other) {
        return other instanceof City city
                && population == city.population
                && foundedYear == city.foundedYear
                && name.equals(city.name);
    }

    @id86240433 (@Override)
    public int hashCode() {
        return Objects.hash(name, population, foundedYear);
    }

    @id86240433 (@Override)
    public String toString() {
        return String.format("Город{название='%s', население=%d, год основания=%d}",
                name, population, foundedYear);
    }
}