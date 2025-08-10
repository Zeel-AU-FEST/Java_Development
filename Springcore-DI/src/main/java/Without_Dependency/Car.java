package Without_Dependency;

public class Car {
    private Engine engine;
    //setter Injection
    public void setEngine(Engine engine) {
        this.engine = engine;
    }

    //constructor Injection
    public Car(String engineType) {
        this.engine = EngineFactory.getEngine(engineType); // Factory call
    }

    public void startCar() {
        engine.start(); // Polymorphic call
    }
}