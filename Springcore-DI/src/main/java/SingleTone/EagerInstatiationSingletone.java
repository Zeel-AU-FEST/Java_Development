package SingleTone;

public class EagerInstatiationSingletone {
    // 1. Create a private static instance of the class
    private static EagerInstatiationSingletone instance = new EagerInstatiationSingletone();

    // 2. Make the constructor private so no one else can instantiate it
    private EagerInstatiationSingletone() {
        // initialization logic, if any
    }

    // 3. Provide a public method to access the instance
    public static EagerInstatiationSingletone getInstance() {
        return instance;
    }

    // Optional: some method to test
    public void showMessage() {
        System.out.println("Singleton instance working!");
    }

    public static void main(String[] args) {
        // Access the Singleton instance
        EagerInstatiationSingletone s1 = EagerInstatiationSingletone.getInstance();
        s1.showMessage();

        // Check if another reference points to the same object
        EagerInstatiationSingletone s2 = EagerInstatiationSingletone.getInstance();
        System.out.println(s1 == s2); // Output: true
    }
}
