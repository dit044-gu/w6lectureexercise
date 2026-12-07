import java.util.List;

class Car {}


interface Factory<X> {
    X make();
}

class CarFactory implements Factory<Car> {
    public Car make() {
        return new Car();
    }
}

class Garage<X> {
    private List<X> cars;
    private Factory<X> carFactory;

    void addCar() {
        cars.add(carFactory.make());
    }
}

public class CarStuff {
}
