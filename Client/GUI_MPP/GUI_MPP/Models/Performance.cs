using System;

namespace GUI_MPP.Models;

public class Performance(int? id, int soldSeats, int totalSeats, string location, DateTime dateTime, Artist artist) : BaseEntity<int?> (id)
{
    public Artist Artist { get; set; } = artist;
    public DateTime DateTime { get; set; } = dateTime;
    public string Location { get; set; } = location;
    public int TotalSeats { get; set; } = totalSeats;
    public int SoldSeats { get; set; } = soldSeats;
}