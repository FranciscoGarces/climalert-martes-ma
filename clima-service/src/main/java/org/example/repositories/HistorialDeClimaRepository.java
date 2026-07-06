package org.example.repositories;

import org.example.models.ClimaRecord;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Queue;

public interface HistorialDeClimaRepository {
  List<ClimaRecord> getLatestEventsDesde(LocalDateTime fechaDesde);

  void save(ClimaRecord clima);

  List<ClimaRecord> obtenerHistorialCompleto();
}
