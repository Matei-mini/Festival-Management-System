using System;
using System.Collections.Generic;
using System.Linq;
using GUI_MPP.Models;

namespace GUI_MPP.Repository;

public class PerformanceRepository : IBaseRepository<int?, Performance>
{
    private readonly List<Performance> _list = [];

    public PerformanceRepository()
    {
        SeedData();
        Console.WriteLine("SeedData called");
    }
    
    private void SeedData()
    {
        var artist1 = new Artist(1, "Coldplay");
        var artist2 = new Artist(2, "Drake");
        var artist3 = new Artist(3, "Adele");

        _list.Add(new Performance(
            1,
            30,
            100,
            "London",
            new DateTime(2026, 4, 1, 14, 30 , 0),
            artist1
        ));

        _list.Add(new Performance(
            2,
            50,
            150,
            "Paris",
            new DateTime(2026, 4, 1, 15, 20, 0),
            artist2
        ));

        _list.Add(new Performance(
            3,
            120,
            200,
            "Berlin",
            new DateTime(2026, 4, 2, 17, 30, 0),
            artist3
        ));
    }

    public List<Performance> FindByDate(DateTime dateTime)
    {
        return _list.FindAll(p => p.DateTime.Date == dateTime.Date);
    }

    public List<Performance> FindAll()
    {
        return _list.ToList();
    }

    public Performance? FindById(int? id)
    {
        return _list.FirstOrDefault(p => p.Id == id);
    }

    public Performance Save(Performance entity)
    {
        _list.Add(entity);
        return entity;
    }

    public Performance? Update(Performance entity)
    {
        var existing = _list.FirstOrDefault(p=>p.Id == entity.Id);

        if (existing == null)
            return null;
        
        existing.Artist = entity.Artist;
        existing.DateTime = entity.DateTime;
        existing.Location = entity.Location;
        existing.SoldSeats = entity.SoldSeats; 
        existing.TotalSeats = entity.TotalSeats;
            
        return entity;
    }

    public void Delete(int? id)
    {
        _list.RemoveAll(p => p.Id == id);
    }
    
}