package pe.com.demos.simplecleancrud.repository;

import pe.com.demos.simplecleancrud.entity.Car;

import java.util.List;
import java.util.Optional;

public interface CarRepository {

    Car save(Car car);

    List<Car> getAll();

    Optional<Car> getById(String id);

}
