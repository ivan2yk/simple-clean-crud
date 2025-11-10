package pe.com.demos.simplecleancrud.service;

import pe.com.demos.simplecleancrud.entity.Car;
import pe.com.demos.simplecleancrud.repository.CarRepository;

import java.util.List;

public class CarPersistenceServiceImpl implements CarPersistenceService {

    private CarRepository carRepository;

    public CarPersistenceServiceImpl(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    @Override
    public List<Car> getAll() {
        return carRepository.getAll();
    }

}
