package models;

public class Booking {
    private Tour tour;
    private Hotel hotel;
    private Customer customer;
    private int nights;

    public Booking(Tour tour, Hotel hotel, Customer customer, int nights) {
        this.tour = tour;
        this.hotel = hotel;
        this.customer = customer;
        this.nights = nights;
    }

    public Tour getTour() { return tour; }
    public Hotel getHotel() { return hotel; }
    public Customer getCustomer() { return customer; }
    public int getNights() { return nights; }

    @Override
    public String toString() {
        return "Booking{tour=" + tour.getName() +
                ", hotel=" + hotel.getName() +
                ", customer=" + customer.getName() +
                ", nights=" + nights + "}";
    }
}
