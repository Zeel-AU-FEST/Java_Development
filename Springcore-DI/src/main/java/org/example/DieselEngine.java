package org.example;
public class DieselEngine implements IEngine{
    DieselEngine()
    {
        System.out.println("Hey i am Diesel Engine");
    }
    @Override
    public String start() {
        return "diesel";
    }
}