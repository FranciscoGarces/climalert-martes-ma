package org.example.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record WeatherApiDTO(Current current) {
  public record Current(
      @JsonProperty("temp_c") float tempC,
      float humidity
  ) {}
}
