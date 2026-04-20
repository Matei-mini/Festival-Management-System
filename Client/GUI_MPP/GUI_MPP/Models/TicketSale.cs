namespace GUI_MPP.Models;

public class TicketSale(int? id, Employee employee, Performance performance, string buyerName, int nrSeats) : BaseEntity<int?> (id)
{
    public Employee Employee { get; set; } = employee;
    public Performance Performance { get; set; } = performance;
    public string BuyerName { get; set; } = buyerName;
    public int NrSeats { get; set; } = nrSeats;
}