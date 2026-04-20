using System;
using System.Collections.Generic;
using System.Globalization;
using System.Linq;
using GUI_MPP.DTO;
using GUI_MPP.Models;
using GUI_MPP.Repository;

namespace GUI_MPP.Service;

public class FestivalService : IFestivalService
{
    private readonly ArtistRepository _artistRepository;
    private readonly PerformanceRepository _performanceRepo;
    private readonly EmployeeRepository _employeeRepository;
    private readonly TicketSaleRepository _ticketSaleRepository;
    private Employee? CurrentEmployee { get; set; }

    public FestivalService(ArtistRepository artistRepository, PerformanceRepository performanceRepo, EmployeeRepository employeeRepository, TicketSaleRepository ticketSaleRepository)
    {
        _artistRepository = artistRepository;
        _performanceRepo = performanceRepo;
        _employeeRepository = employeeRepository;
        _ticketSaleRepository = ticketSaleRepository;
    }
    
    
    public Employee? Login(string username, string pass)
    {
        var employee = _employeeRepository.FindByName(username);
        if (employee == null)
            return null;
        if (employee.Password != pass)
            return null;
        CurrentEmployee = employee;
        return employee;
    }

    public List<PerformanceDto> GetAllPerformances()
    {
        return _performanceRepo.FindAll().Select(p=> new PerformanceDto(p.Id, p.Artist.Name, p.DateTime.Date.ToString("yyyy-MM-dd", CultureInfo.InvariantCulture),p.Location, p.TotalSeats-p.SoldSeats, p.SoldSeats)).ToList();
    }
    
    public List<PerformanceDto> GetPerformancesByDate(string date)
    {
        DateTime inputDate = DateTime.Parse(date);
        var list = _performanceRepo.FindAll();
        return list.Where(p => p.DateTime.Date == inputDate.Date).Select(p =>
            new PerformanceDto(p.Id,p.Artist.Name, p.DateTime.TimeOfDay.ToString(), p.Location, p.TotalSeats - p.SoldSeats, p.SoldSeats)).ToList();
    }

    public void Purchase(int? performanceId, string BuyerName, int seats)
    {
        if (performanceId == null)
            return;
        var performance = _performanceRepo.FindById(performanceId);
        if  (performance == null)
            return;
        if (performance.SoldSeats + seats > performance.TotalSeats)
            return;
        var newPerformance = new Performance(performance.Id, performance.SoldSeats + seats, performance.TotalSeats,performance.Location, performance.DateTime, performance.Artist);
        _performanceRepo.Update(newPerformance);
        Console.WriteLine($"Purchased seats: {newPerformance.SoldSeats}");
        var ticketSale = new TicketSale(new Random().Next(1, 200),CurrentEmployee, newPerformance, BuyerName, seats);
        _ticketSaleRepository.Save(ticketSale);
    }

}