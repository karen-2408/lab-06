package com.example.listycity;

/**
* This is a class represents a city
* */
public class City implements Comparable<City> {
    private String city;

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getProvince() {
        return province;
    }

    public void setProvince(String province) {
        this.province = province;
    }

    private String province;

    City(String city, String province){
        this.city = city;
        this.province = province;
    }
    String getCityName(){
        return this.city;
    }
    String getProvinceName(){
        return this.province;
    }

/**
 * This methods compares City objects based on their city name fiels
 * @param o the obejct to be compared
 * @return 0, <1 or >1 if 2 values are equal, a<b or a>b </b></1>
 *
 * */
    @Override
    public int compareTo(City o) {
        City city;
        city = (City) o;
        return this.city.compareTo(city.getCityName());
    }
}
