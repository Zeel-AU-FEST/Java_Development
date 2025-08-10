package Without_Dependency;

public class EngineFactory {
    public static Engine getEngine(String type) {
        if (type.equalsIgnoreCase("petrol")) {
            return new PetrolEngine();
        } else if (type.equalsIgnoreCase("diesel")) {
            return new DieselEngine();
        } else {
            throw new IllegalArgumentException("Unknown engine type: " + type);
        }
    }
}
