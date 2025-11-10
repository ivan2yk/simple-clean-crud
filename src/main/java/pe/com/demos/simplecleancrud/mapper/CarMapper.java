package pe.com.demos.simplecleancrud.mapper;

import pe.com.demos.simplecleancrud.controller.dto.CardWebDto;
import pe.com.demos.simplecleancrud.entity.Car;

public class CarMapper {

    public Car toCar(CardWebDto cardWebDto) {
        Car car = new Car();
        car.setTransmissionType(cardWebDto.getTransmissionType());
        car.setColor(cardWebDto.getColor());
        car.setManufacturedBy(cardWebDto.getManufacturedBy());
        return car;
    }

    public CardWebDto toCardWebDto(Car car) {
        CardWebDto cardWebDto = new CardWebDto();
        cardWebDto.setTransmissionType(car.getTransmissionType());
        cardWebDto.setColor(car.getColor());
        cardWebDto.setManufacturedBy(car.getManufacturedBy());
        return cardWebDto;
    }

}
