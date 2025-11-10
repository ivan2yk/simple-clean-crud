package pe.com.demos.simplecleancrud.repository;

import pe.com.demos.simplecleancrud.entity.Car;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CarRepositoryInMemory implements CarRepository {

    private final List<Car> cars = new ArrayList<>();

    @Override
    public Car save(Car car) {
        cars.add(car);
        return car;
    }

    @Override
    public List<Car> getAll() {
        return cars;
    }

    @Override
    public Optional<Car> getById(String id) {
        return cars.stream()
                .filter(car -> car.getId().equals(id))
                .findFirst();
    }

}
