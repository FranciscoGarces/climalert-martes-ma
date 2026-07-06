package org.example.services;

import org.example.repositories.HistorialDeClimaRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ProcesadorDeDatosService {
  private final HistorialDeClimaRepository historialDeClima;
  private final IEmailService emailNotificator;
  private final List<String> contactosAlerta = List.of("admin@clima.com", "emergencias@clima.com", "meteorologia@clima.com");
  private LocalDateTime ultimaActualizacion = LocalDateTime.now();

  public ProcesadorDeDatosService(HistorialDeClimaRepository historialDeClima, IEmailService emailNotificator) {
    this.historialDeClima = historialDeClima;
    this.emailNotificator = emailNotificator;
  }

  @Scheduled(fixedRate = 60000)
  private void procesarDatos() {
    historialDeClima.getLatestEventsDesde(ultimaActualizacion).forEach(registro -> {
      if (!registro.esCondicionCritica()) {
        contactosAlerta.forEach(email -> emailNotificator
            .enviar(email, "Condicion critica de clima en CABA, detalle: " + registro.detalleClima())

        );
      }
    });
    ultimaActualizacion = LocalDateTime.now();
  }
}
