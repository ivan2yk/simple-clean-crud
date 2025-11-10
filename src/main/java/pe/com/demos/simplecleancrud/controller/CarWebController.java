package pe.com.demos.simplecleancrud.controller;

import pe.com.demos.simplecleancrud.controller.dto.CardWebDto;
import pe.com.demos.simplecleancrud.facade.CarFacade;

import java.util.List;

public class CarWebController {

    private CarFacade carFacade;

    public CarWebController(CarFacade carFacade) {
        this.carFacade = carFacade;
    }

    public List<CardWebDto> getAll() {
        return carFacade.getAll();
    }

}
