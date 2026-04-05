package org.polowinko.newsspamer.model;

public class WeatherInfo {

    public WeatherInfo(String city, double temperature, String description, double feelsLike) {
        this.city = city;
        this.temperature = temperature;
        this.description = description;
        this.feelsLike = feelsLike;
    }

    public String getCity() {
        return city;
    }

    public double getTemperature() {
        return temperature;
    }

    public String getDescription() {
        return description;
    }

    public double getFeelsLike() {
        return feelsLike;
    }

    private final  String city;
    private final double temperature;
    private final String description;
    private final double feelsLike;
}
