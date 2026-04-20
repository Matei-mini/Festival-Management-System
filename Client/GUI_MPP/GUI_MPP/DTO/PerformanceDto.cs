using System;

namespace GUI_MPP.DTO;

public class PerformanceDto
{
    public int? Id { get; set; }
    public string ArtistName { get; set; }
    public string Date { get; set; } 
    public string Location { get; set; } 
    public int AvailableSeats { get; set; } 
    public int SoldSeats { get; set; }
    public string RowColor => AvailableSeats == 0 ? "Red" : "Black";
    
    public PerformanceDto(int? id,string artistName, string date, string location, int availableSeats, int soldSeats)
    {
        Id = id;
        ArtistName = artistName;
        Date = date;
        Location = location;
        AvailableSeats = availableSeats;
        SoldSeats = soldSeats;
    }
}