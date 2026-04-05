package org.polowinko.newsspamer.config;


public class AppConfig {
    private final String city;

    public AppConfig(String city) {
        this.city = city;
    }

    public String getCity() {
        return city;
    }

    public static AppConfig fromEnv() {
        String city =  System.getenv("CITY");
        if (city == null || city.isBlank()) {
            throw new IllegalStateException("CITY is not set.");
        }
         return new AppConfig(city);
    }
}
