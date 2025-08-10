package AutoWiring;

public class Car {
    private Engine engine;

    public Car() {
        System.out.println("Car: No-arg constructor");
    }

    // Constructor injection
    public Car(Engine engine) {
        this.engine = engine;
        System.out.println("Car: Constructor injection");
    }

    // Setter injection
    public void setEngine(Engine engine) {
        this.engine = engine;
        System.out.println("Car: Setter injection");
    }

    public void drive() {
        if (engine != null) {
            engine.start();
            System.out.println("Car is driving...");
        } else {
            System.out.println("No engine found. Cannot drive.");
        }
    }
}
