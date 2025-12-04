package commands;

import services.TourService;

public class ViewToursCommand implements Command {
    private TourService tourService;

    public ViewToursCommand(TourService tourService) {
        this.tourService = tourService;
    }

    @Override
    public void execute() {
        tourService.viewTours();
    }
}
