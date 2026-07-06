package org.example.services;

import org.example.dto.WeatherApiDTO;
import org.example.models.ClimaRecord;
import org.example.repositories.HistorialDeClimaRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import java.time.LocalDateTime;


@Service
public class ClimaService {
  private final HistorialDeClimaRepository historialDeClima;
  private final ProveedorDelClima clima;

  public ClimaService(HistorialDeClimaRepository historialDeClima, ProveedorDelClima clima) {
    this.historialDeClima = historialDeClima;
    this.clima = clima;
  }

  @Scheduled(fixedRate = 300000)
  public void fetchWeatherData() {
    try {
      WeatherApiDTO response = clima.obtenerClima();

      if (response != null) {
        float temperatura = response.current().tempC();
        float humedad = response.current().humidity();

        System.out.println("Clima obtenido en CABA - Temp: " + temperatura + "°C, Humedad: " + humedad + "%");

        historialDeClima.save(new ClimaRecord(humedad, temperatura, LocalDateTime.now()));
      }
    } catch (Exception e) {
      System.err.println("Error al conectarse con WeatherAPI: " + e.getMessage());
    }
  }
}
