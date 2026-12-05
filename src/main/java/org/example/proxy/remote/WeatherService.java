package org.example.proxy.remote;

public class WeatherService implements Weather{

    @Override
    public String getWeather() {
        System.out.println("Weather is hot");
        return "58 degree";
    }
}
