package org.polowinko.newsspamer.weather;

import org.polowinko.newsspamer.model.WeatherInfo;

public interface WeatherClient {
    WeatherInfo getWeather(String city);
}
