package org.example.repositories.inmemory;

import org.example.models.ClimaRecord;
import org.example.repositories.HistorialDeClimaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;


@Repository
public class inmemoryHistorialDeClimaRepository implements HistorialDeClimaRepository {
  private final List<ClimaRecord> historialDeClima = new ArrayList<>();


  @Override
  public List<ClimaRecord> getLatestEventsDesde(LocalDateTime desde) {
    return historialDeClima.stream().filter(clima -> clima.fecha().isAfter(desde)).toList();
  }

  @Override
  public void save(ClimaRecord clima) {
    historialDeClima.add(clima);
  }
  @Override
  public List<ClimaRecord> obtenerHistorialCompleto() {
    return List.copyOf(historialDeClima);
  }

}
