package pe.com.demos.simplecleancrud.service;

import pe.com.demos.simplecleancrud.entity.Car;

import java.util.List;

public interface CarPersistenceService {

    List<Car> getAll();

}
