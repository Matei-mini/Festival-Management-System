using System.Collections.Generic;
using System.Linq;
using GUI_MPP.Models;

namespace GUI_MPP.Repository;

public class TicketSaleRepository : IBaseRepository<int?, TicketSale>
{
    private readonly List<TicketSale> _list = [];


    public List<TicketSale> FindAll()
    {
        return _list.ToList();
    }

    public TicketSale? FindById(int? id)
    {
        return _list.FirstOrDefault(t=>t.Id == id);
    }

    public TicketSale Save(TicketSale entity)
    {
        _list.Add(entity);
        return entity;
    }

    public TicketSale? Update(TicketSale entity)
    {
        var existing = _list.FirstOrDefault(t=>t.Id == entity.Id);
        if (existing == null)
            return null;
        existing.Performance = entity.Performance;
        existing.Employee = entity.Employee;
        existing.BuyerName = entity.BuyerName;
        existing.NrSeats = entity.NrSeats;
        return existing;
    }

    public void Delete(int? id)
    {
        _list.RemoveAll(t => t.Id == id);
    }
}