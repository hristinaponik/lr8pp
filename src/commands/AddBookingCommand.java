package commands;

import models.*;
import services.TourService;

import java.util.Scanner;

public class AddBookingCommand implements Command {
    private TourService tourService;
    private Scanner scanner = new Scanner(System.in);

    public AddBookingCommand(TourService tourService) {
        this.tourService = tourService;
    }

    @Override
    public void execute() {
        System.out.println("Оберіть клієнта зі списку або введіть нового:");
        System.out.println("0. Додати нового клієнта");

        // Виводимо список клієнтів
        int i = 1;
        for (Customer c : tourService.getCustomers()) {
            System.out.println(i + ". " + c.getName() + " (" + c.getEmail() + ")");
            i++;
        }

        System.out.print("Ваш вибір: ");
        int choice;
        try {
            choice = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Помилка: введіть число.");
            return;
        }

        Customer customer;
        if (choice == 0) {
            // Додаємо нового клієнта
            System.out.print("Введіть ім'я та прізвище клієнта: ");
            String name = scanner.nextLine();
            System.out.print("Введіть email клієнта: ");
            String email = scanner.nextLine();
            customer = new Customer(name, email);
            tourService.addCustomer(customer);
        } else {
            customer = tourService.getCustomerByIndex(choice - 1);
            if (customer == null) {
                System.out.println("Неправильний вибір клієнта.");
                return;
            }
        }

        // Вибір туру
        System.out.print("Введіть назву туру: ");
        String tourName = scanner.nextLine();
        Tour tour = tourService.getTourByName(tourName);
        if (tour == null) {
            System.out.println("Тур не знайдено!");
            return;
        }

        // Введення готелю та ночей
        System.out.print("Введіть назву готелю: ");
        String hotelName = scanner.nextLine();
        System.out.print("Введіть кількість зірок готелю: ");
        int stars = Integer.parseInt(scanner.nextLine());
        System.out.print("Введіть ціну за ніч: ");
        double pricePerNight = Double.parseDouble(scanner.nextLine());
        Hotel hotel = new Hotel(hotelName, stars, pricePerNight);

        System.out.print("Введіть кількість ночей: ");
        int nights = Integer.parseInt(scanner.nextLine());

        Booking booking = new Booking(tour, hotel, customer, nights);
        tourService.addBooking(booking);
    }
}
