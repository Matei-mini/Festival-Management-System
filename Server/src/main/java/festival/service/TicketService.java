package festival.service;

import festival.model.Employee;
import festival.model.Performance;
import festival.model.TicketSale;
import festival.repository.jdbc.PerformanceDBRepository;
import festival.repository.jdbc.TicketSaleDBRepository;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class TicketService {
    private final PerformanceDBRepository performanceRepo;
    private final TicketSaleDBRepository ticketSaleRepo;
    private final static Logger logger = LogManager.getLogger(TicketService.class);

    public TicketService(PerformanceDBRepository performanceDBRepository, TicketSaleDBRepository ticketSaleDBRepository){
        this.performanceRepo = performanceDBRepository;
        this.ticketSaleRepo = ticketSaleDBRepository;
    }

    public boolean purchase(Employee currentEmployee, int performanceId, String buyerName, int seats){
        logger.info("Purchase method started.");
        Performance performance = performanceRepo.findById(performanceId);
        if (performance == null) {
            logger.warn("PerformanceId not found.");
            return false;
        }
        if(performance.getSoldSeats() + seats > performance.getTotalSeats()){
            logger.warn("Not enough seats for the purchase.");
            return false;
        }
        Performance newPerformance =new Performance(performance.getId(), performance.getSoldSeats() + seats, performance.getTotalSeats(),
                performance.getLocation(), performance.getTime(), performance.getDate(), performance.getArtist());
        performanceRepo.update(newPerformance);
        ticketSaleRepo.save(new TicketSale(currentEmployee, newPerformance, buyerName, seats));
        logger.info("Purchase method ended.");
        return true;
    }
}
