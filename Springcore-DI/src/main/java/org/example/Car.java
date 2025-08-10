package org.example;
public class Car {

    IEngine engine;

    public void setEngine(IEngine engine) {
        this.engine = engine;
        System.out.println("Setter Dependency Injection");
        System.out.println(engine.start());

    }

    Car()
    {
        System.out.println("Car..");
    }

    public Car(IEngine engine) {
        this.engine = engine;
        System.out.println("Constructor dependency Injection");
        System.out.println(engine.start());

    }

}