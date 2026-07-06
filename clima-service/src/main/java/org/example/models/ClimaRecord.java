package org.example.models;

import java.time.LocalDateTime;

public record ClimaRecord(Float humedad, Float temperatura, LocalDateTime fecha) {
  public boolean esCondicionCritica() {
    return this.temperatura > 35 && this.humedad > 60;
  }

  public String detalleClima(){
    return "Humedad: " + humedad + " - Temperatura: " + temperatura + " - Fecha: " + fecha;
  }
}
