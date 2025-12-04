package commands;

import services.TourService;

public class SortToursCommand implements Command {
    private TourService tourService;

    public SortToursCommand(TourService tourService) {
        this.tourService = tourService;
    }

    @Override
    public void execute() {
        tourService.sortToursByPrice();
    }
}
