package org.example.proxy.local;

import org.example.proxy.remote.Weather;
import org.example.proxy.remote.WeatherService;

public class WeatherProxy implements Weather {
    WeatherService weatherService;

    WeatherProxy()
    {
        weatherService = new WeatherService();

    }

    @Override
    public String getWeather() {

        Authentication();
        OpenConnection();
        return sendHttpService();
    }

    public void Authentication()
    {
        System.out.println("Authenticating ...");
    }

    public void OpenConnection()
    {
        System.out.println("Opening Connection");
    }

    public String sendHttpService()
    {
        return weatherService.getWeather();
    }

}
