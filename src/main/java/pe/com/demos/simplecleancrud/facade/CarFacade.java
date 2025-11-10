package pe.com.demos.simplecleancrud.facade;

import pe.com.demos.simplecleancrud.controller.dto.CardWebDto;
import pe.com.demos.simplecleancrud.mapper.CarMapper;
import pe.com.demos.simplecleancrud.service.CarPersistenceService;

import java.util.List;
import java.util.stream.Collectors;

public class CarFacade {

    private CarPersistenceService carPersistenceService;
    private CarMapper carMapper;

    public CarFacade(CarPersistenceService carPersistenceService, CarMapper carMapper) {
        this.carPersistenceService = carPersistenceService;
        this.carMapper = carMapper;
    }

    public List<CardWebDto> getAll() {
        return carPersistenceService.getAll()
                .stream()
                .map(carMapper::toCardWebDto)
                .collect(Collectors.toList());
    }

}
