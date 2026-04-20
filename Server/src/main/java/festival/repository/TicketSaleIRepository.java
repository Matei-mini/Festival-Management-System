package festival.repository;

import festival.model.Performance;
import festival.model.TicketSale;

import java.util.List;

public interface TicketSaleIRepository extends IRepository<Integer, TicketSale> {
    List<TicketSale> findByPerformanceId(Integer id);
}
