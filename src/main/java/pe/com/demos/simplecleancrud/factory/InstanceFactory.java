package pe.com.demos.simplecleancrud.factory;

import pe.com.demos.simplecleancrud.facade.CarFacade;
import pe.com.demos.simplecleancrud.mapper.CarMapper;
import pe.com.demos.simplecleancrud.repository.CarRepository;
import pe.com.demos.simplecleancrud.repository.CarRepositoryInMemory;
import pe.com.demos.simplecleancrud.service.CarPersistenceService;
import pe.com.demos.simplecleancrud.service.CarPersistenceServiceImpl;

public class InstanceFactory {

    private CarFacade carFacade;
    private CarPersistenceService carPersistenceService;
    private CarRepository inMemoryCarRepository;
    private CarMapper carMapper;

    private InstanceFactory(){}

    private static InstanceFactory instanceFactory;

    public static InstanceFactory getInstance() {
        if (instanceFactory == null) {
            instanceFactory = new InstanceFactory();
        }
        return instanceFactory;
    }

    public CarMapper newCarMapperInstance() {
        if (carMapper == null) {
            carMapper = new CarMapper();
        }
        return carMapper;
    }

    public CarFacade newCarFacadeInstance() {
        if (carFacade == null) {
            CarPersistenceService persistenceService = newInMemoryCarServiceInstance();
            CarMapper carMapper = newCarMapperInstance();
            carFacade = new CarFacade(persistenceService, carMapper);
        }
        return carFacade;
    }

    public CarRepository newInMemoryCarRepositoryInstance() {
        if (inMemoryCarRepository == null) {
            inMemoryCarRepository = new CarRepositoryInMemory();
        }
        return inMemoryCarRepository;
    }

    public CarPersistenceService newInMemoryCarServiceInstance() {
        if (carPersistenceService == null) {
            CarRepository carRepository = newInMemoryCarRepositoryInstance();
            carPersistenceService = new CarPersistenceServiceImpl(carRepository);
        }
        return carPersistenceService;
    }

}
