package commands;

import models.Tour;
import services.TourService;
import java.util.Scanner;

public class AddTourCommand implements Command {
    private TourService tourService;
    private Scanner scanner = new Scanner(System.in);

    public AddTourCommand(TourService tourService) {
        this.tourService = tourService;
    }

    @Override
    public void execute() {
        System.out.print("Введіть назву туру: ");
        String name = scanner.nextLine();

        System.out.print("Введіть ціну: ");
        double price;
        try {
            price = Double.parseDouble(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Помилка: введіть число.");
            return;
        }

        System.out.print("Введіть опис туру: ");
        String description = scanner.nextLine();

        Tour tour = new Tour(name, price, description);
        tourService.addTour(tour);
    }
}
