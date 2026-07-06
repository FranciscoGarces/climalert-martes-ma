package org.example.services;

import org.example.dto.WeatherApiDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class WeatherApiProveedorDeClima implements ProveedorDelClima {

  private final RestClient restClient;

  @Value("${weatherapi.key}")
  private String apiKey;

  @Value("${weatherapi.location}")
  private String location;

  public WeatherApiProveedorDeClima(RestClient restClient) {
    this.restClient = restClient;
  }

  @Override
  public WeatherApiDTO obtenerClima() {
    return restClient.get()
        .uri("http://api.weatherapi.com/v1/current.json?key={key}&q={q}&aqi=no", apiKey, location)
        .retrieve()
        .body(WeatherApiDTO.class);
  }
}
