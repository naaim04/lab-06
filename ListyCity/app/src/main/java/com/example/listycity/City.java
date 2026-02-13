package com.example.listycity;
/**
 * This is a class that defines a City.
 */
public class City implements Comparable<City> {
    private String city;
    private String province;
    /**
     * This constructs a new City that has a name and a province
     * @param city
     *     name of the city
     * @param province
     *     return name of the province
     */
    City(String city, String province){
        this.city = city;
        this.province = province;
    }
    /**
     * This gets city name
     * @return
     *     The city name
     */
    String getCityName(){
        return this.city;
    }
    /**
     * This gets province name
     * @return
     *     The province name
     */
    String getProvinceName(){
        return this.province;
    }
    /**
     * This compares to city by there name
     * @param other
     *     The city to compare with
     * @return
     *     returns a negative integer, zero, or a positive integer if this city name is
     *     less than, equal to, or greater than the other city name respectively
     */

    @Override
    public int compareTo(City other) {
        return this.city.compareTo(other.getCityName());
    }
    /**
     * This is a class that checks if two city objects are equal based on name and province
     * @param o
     *      The object to compare with
     * @return
     *       return true if both city and province are equal, false if not
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        City city1 = (City) o;
        return city.equals(city1.city) && province.equals(city1.province);
    }

}
