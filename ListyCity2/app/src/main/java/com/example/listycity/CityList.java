package com.example.listycity;

    /**
    * This class holds the ciy type objects in a list
    * */

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CityList {
    private List<City> cities = new ArrayList<>();


    /**
    * This returns add a city object to the cities list
    * @param city
     *          This is a City Object we want to add to the List
     * @throws IllegalArgumentException if the city already exists
    * */
    public void add(City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.add(city);
    }

    /**
     * This method sorts the list of cities
     * @return  a sorted list
    * */
    public List<City> getCities() {
        List<City> list = cities;
        Collections.sort(list);
        return list;
    }

    /**
     * Checks whether the given city exists in the list.
     * @param city the city to check for
     * @return true if the city is in the list, false otherwise
     */
    public boolean hasCity(City city) {
        return cities.contains(city);
    }

    /**
     * Removes the given city from the list if it exists.
     * @param city the city to remove
     * @throws IllegalArgumentException if the city is not in the list
     */
    public void delete(City city) {
        if (!cities.contains(city)) {
            throw new IllegalArgumentException("City not found in list");
        }
        cities.remove(city);
    }

    /**
     * Returns the number of cities currently in the list.
     * @return the number of cities
     */
    public int countCities() {
        return cities.size();
    }



}
