package org.polowinko.newsspamer.weather;

import org.polowinko.newsspamer.model.WeatherInfo;

public class StubWeatherClient implements WeatherClient {

    @Override
    public WeatherInfo getWeather(String city) {
        return new WeatherInfo(city,12.5,"Cloudy",10.0);
    }
}
