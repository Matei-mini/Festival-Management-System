package festival.service;

import festival.model.Performance;
import festival.repository.jdbc.PerformanceDBRepository;
import festival.webSocket.MyWebSocketHandler;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class PerformanceService {
    private final MyWebSocketHandler handler;
    private final PerformanceDBRepository performanceRepo;
    private final static Logger logger = LogManager.getLogger(PerformanceService.class);

    public PerformanceService(PerformanceDBRepository performanceDBRepository, MyWebSocketHandler handler){
        this.performanceRepo = performanceDBRepository;
        this.handler = handler;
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

    public Performance getPerformanceById(Integer id){
        logger.info("getPerformanceById started.");
        return performanceRepo.findById(id);
    }

    public Performance save(Performance performance){

        Performance entity = performanceRepo.save(performance);
        handler.notifyClients();
        return entity;
    }

    public Performance update(Performance performance){
        Performance entity = performanceRepo.update(performance);
        handler.notifyClients();
        return entity;
    }

    public void delete(Integer performanceId){
        performanceRepo.delete(performanceId);
        handler.notifyClients();
    }
}
