package pe.com.demos.simplecleancrud.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import pe.com.demos.simplecleancrud.entity.Car;
import pe.com.demos.simplecleancrud.repository.CarRepository;

import java.util.Arrays;
import java.util.List;

class CarPersistenceServiceImplTest {

    @Mock
    private CarRepository carRepository;
    private CarPersistenceService carPersistenceService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        carPersistenceService = new CarPersistenceServiceImpl(carRepository);
    }

    @Test
    void getAll() {
        List<Car> mockCars = Arrays.asList(new Car(), new Car(), new Car());

        Mockito.when(carRepository.getAll()).thenReturn(mockCars);

        List<Car> cars = carPersistenceService.getAll();

        Assertions.assertEquals(mockCars.size(), cars.size());
    }

}