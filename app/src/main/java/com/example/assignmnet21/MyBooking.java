package com.example.assignmnet21;

public class MyBooking
{
    private String id;
    private String movieName;
    private String poster;
    private long timestamp;
    private int tickets;



    public MyBooking() {}

    public MyBooking(String id, String movieName, String posterUrl, long timestamp, int tickets) {
        this.id = id;
        this.movieName = movieName;
        this.poster = posterUrl;
        this.timestamp = timestamp;
        this.tickets = tickets;
    }

    public String getId() { return id; }
    public String getMovieName() { return movieName; }
    public String getPoster() { return poster; }
    public long getTimestamp() { return timestamp; }
    public int getTickets() { return tickets; }
}
