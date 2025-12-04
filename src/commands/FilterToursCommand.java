package commands;

import services.TourService;
import java.util.Scanner;

public class FilterToursCommand implements Command {
    private TourService tourService;
    private Scanner scanner = new Scanner(System.in);

    public FilterToursCommand(TourService tourService) {
        this.tourService = tourService;
    }

    @Override
    public void execute() {
        System.out.print("Введіть максимальну ціну: ");
        double maxPrice;
        try {
            maxPrice = Double.parseDouble(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Помилка: введіть число.");
            return;
        }
        tourService.filterToursByMaxPrice(maxPrice);
    }
}
