package festival.repository;

import festival.model.Performance;

import java.time.LocalDate;
import java.util.List;

public interface PerformanceIRepository extends IRepository<Integer, Performance> {
    List<Performance> findByDate(LocalDate date);
    void updateSoldSeats(Performance performance, Integer seats);
}
