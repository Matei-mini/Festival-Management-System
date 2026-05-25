package festival.model;

public class TicketSale extends BaseEntity<Integer>{
    private Employee employee;
    private Performance performance;
    private String buyer;
    private int seats;

    public TicketSale(Employee employee, Performance performance, String buyer, int seats) {
        super(null);
        this.employee = employee;
        this.performance = performance;
        this.buyer = buyer;
        this.seats = seats;
    }

    public TicketSale(Integer id, Employee employee, Performance performance, String buyer, int seats) {
        super(id);
        this.employee = employee;
        this.performance = performance;
        this.buyer = buyer;
        this.seats = seats;
    }

    public int getSeats() {
        return seats;
    }

    public void setSeats(int seats) {
        this.seats = seats;
    }

    public String getBuyer() {
        return buyer;
    }

    public void setBuyer(String buyer) {
        this.buyer = buyer;
    }

    public Performance getPerformance() {
        return performance;
    }

    public void setPerformance(Performance performanceParameter) {
        this.performance = performanceParameter;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    public Integer getEmployeeId(){
        return employee.getId();
    }

    public Integer getPerformanceId(){
        return performance.getId();
    }
}
