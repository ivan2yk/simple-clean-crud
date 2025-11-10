package pe.com.demos.simplecleancrud;

import pe.com.demos.simplecleancrud.controller.CarWebController;
import pe.com.demos.simplecleancrud.controller.dto.CardWebDto;
import pe.com.demos.simplecleancrud.factory.InstanceFactory;

import java.util.List;

public class SimpleCarCrudMain {

    public static void main(String[] args) {
        CarWebController carWebController = new CarWebController(InstanceFactory.getInstance().newCarFacadeInstance());
        List<CardWebDto> cars = carWebController.getAll();

        cars.forEach(cardWebDto -> System.out.println(cardWebDto));
    }

}
