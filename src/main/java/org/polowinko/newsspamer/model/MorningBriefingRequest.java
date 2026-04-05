package org.polowinko.newsspamer.model;

import java.util.List;

public class MorningBriefingRequest {

    public MorningBriefingRequest(String city, WeatherInfo weatherInfo, List<NewsItem> news) {
        this.city = city;
        this.weatherInfo = weatherInfo;
        this.news = news;
    }

    public String getCity() {
        return city;
    }

    public WeatherInfo getWeatherInfo() {
        return weatherInfo;
    }

    public List<NewsItem> getNews() {
        return news;
    }

    private final String city;
    private final WeatherInfo weatherInfo;
    private final List<NewsItem> news;

}
