package org.example;
public class PetrolEngine implements IEngine{
    PetrolEngine()
    {
        System.out.println("Hey I am PetrolEngine");
    }
    @Override
    public String start() {
        return "Petrol";
    }
}