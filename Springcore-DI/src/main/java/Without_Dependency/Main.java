package Without_Dependency;

import java.lang.reflect.Field;

public class Main {
    public static void main(String[] args) throws Exception {

        // Constructor Injection
        Car car = new Car("petrol"); // PetrolEngine
        car.startCar();              // Output: Starting petrol engine...

        // Setter Injection
        car.setEngine(new DieselEngine());
        car.startCar();              // Output: Starting diesel engine...

        // Reflection Injection
        Car car2 = new Car("petrol"); // Will be overridden
        injectEngineUsingReflection(car2, new DieselEngine());
        car2.startCar();              // Output: Starting Diesel engine...
    }

    public static void injectEngineUsingReflection(Car car, Engine engine) throws Exception {
        Field field = car.getClass().getDeclaredField("engine");
        field.setAccessible(true);         // Bypass private access
        field.set(car, engine);            // Inject dependency
    }
}
