package festival.service;

import festival.model.Performance;
import festival.repository.jdbc.PerformanceDBRepository;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.time.LocalDate;
import java.util.List;

public class PerformanceService {
    private final PerformanceDBRepository performanceRepo;
    private final static Logger logger = LogManager.getLogger(PerformanceService.class);

    public PerformanceService(PerformanceDBRepository performanceDBRepository){
        this.performanceRepo = performanceDBRepository;
    }

    public List<Performance> getAllPerformances(){
        logger.info("GetAllPerformances started.");
        return performanceRepo.findAll();
    }

    public List<Performance> getPerformancesByDate(String date){
        logger.info("GetPerformancesByDate started.");
        LocalDate localDate = LocalDate.parse(date);
        return performanceRepo.findByDate(localDate);

    }
}
