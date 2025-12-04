package services;

import models.Tour;
import models.Booking;
import models.Customer; // <-- додати цей імпорт
import java.util.ArrayList;
import java.util.List;

public class TourService {
    private List<Tour> tours = new ArrayList<>();
    private List<Booking> bookings = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();

    public void addTour(Tour tour) {
        tours.add(tour);
        System.out.println("Додано тур: " + tour);
    }

    public List<Tour> getTours() {
        return tours;
    }

    public void viewTours() {
        if (tours.isEmpty()) {
            System.out.println("Список турів порожній.");
        } else {
            System.out.println("Список турів:");
            for (Tour tour : tours) {
                System.out.println(tour);
            }
        }
    }

    public void sortToursByPrice() {
        tours.sort((t1, t2) -> Double.compare(t1.getPrice(), t2.getPrice()));
        System.out.println("Тури відсортовані за ціною.");
    }

    public void filterToursByMaxPrice(double maxPrice) {
        System.out.println("Тури до ціни " + maxPrice + ":");
        boolean found = false;
        for (Tour tour : tours) {
            if (tour.getPrice() <= maxPrice) {
                System.out.println(tour);
                found = true;
            }
        }
        if (!found) System.out.println("Тури не знайдено.");
    }

    public Tour getTourByName(String name) {
        for (Tour tour : tours) {
            if (tour.getName().equalsIgnoreCase(name)) {
                return tour;
            }
        }
        return null;
    }

    public void addBooking(Booking booking) {
        bookings.add(booking);
        System.out.println("Додано бронювання: " + booking);
    }

    public void viewBookings() {
        if (bookings.isEmpty()) {
            System.out.println("Бронювання відсутні.");
        } else {
            System.out.println("Список бронювань:");
            for (Booking b : bookings) {
                System.out.println(b);
            }
        }
    }

    // ------------------------------
    // Методи для роботи з клієнтами
    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    public List<Customer> getCustomers() {
        return customers;
    }

    public Customer getCustomerByIndex(int index) {
        if (index >= 0 && index < customers.size()) {
            return customers.get(index);
        }
        return null;
    }
    // ------------------------------
}
