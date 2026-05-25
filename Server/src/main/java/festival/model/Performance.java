package festival.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Performance extends BaseEntity<Integer>{
    private Artist artist;
    private LocalDate date;
    private LocalTime time;
    private String location;
    private int totalSeats;
    private int soldSeats;

    public Performance(){
        super(null);
    }

    public Performance( int soldSeats, int totalSeats, String location, LocalTime time, LocalDate date, Artist artist) {
        super(null);
        this.soldSeats = soldSeats;
        this.totalSeats = totalSeats;
        this.location = location;
        this.time = time;
        this.date = date;
        this.artist = artist;
    }

    public Performance(Integer id, int soldSeats, int totalSeats, String location, LocalTime time, LocalDate date, Artist artist) {
        super(id);
        this.soldSeats = soldSeats;
        this.totalSeats = totalSeats;
        this.location = location;
        this.time = time;
        this.date = date;
        this.artist = artist;
    }


    public int getSoldSeats() {
        return soldSeats;
    }

    public void setSoldSeats(int soldSeats) {
        this.soldSeats = soldSeats;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public int getTotalSeats() {
        return totalSeats;
    }

    public void setTotalSeats(int totalSeats) {
        this.totalSeats = totalSeats;
    }

    public LocalTime getTime() {
        return time;
    }

    public void setTime(LocalTime time) {
        this.time = time;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Artist getArtist() {
        return artist;
    }

    public void setArtist(Artist artist) {
        this.artist = artist;
    }

    public Integer getArtistId(){
        return artist.getId();
    }
}
