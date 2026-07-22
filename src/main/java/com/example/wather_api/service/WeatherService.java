package com.example.wather_api.service;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import org.springframework.stereotype.Service;

@Service
public class WeatherService {
    private final HttpClient client = HttpClient.newHttpClient();

    public Object getWeather() throws IOException, InterruptedException {
        try {
            HttpRequest request = HttpRequest.newBuilder().uri(new URI(
                    "https://api.open-meteo.com/v1/forecast?latitude=51.50853&longitude=-0.12574&current=temperature_2m,relative_humidity_2m,wind_speed_10m,weather_code"))
                    .header("Accept", "application/json").GET().build();
            var res = client.send(request, HttpResponse.BodyHandlers.ofString());
            System.out.println(res.body());
            return res.body();
        } catch (URISyntaxException e) {
            throw new RuntimeException("An error occured" + e.getMessage());
        }
    }
}