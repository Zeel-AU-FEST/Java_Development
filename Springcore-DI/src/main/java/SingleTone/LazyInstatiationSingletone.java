package SingleTone;

public class LazyInstatiationSingletone {
    // 1. Static reference, but not initialized at class loading time
    private static LazyInstatiationSingletone instance;

    // 2. Private constructor to prevent external instantiation
    private LazyInstatiationSingletone() {
        System.out.println("Singleton instance created lazily!");
    }

    // 3. Public static method to return the instance (lazy initialization)
    public static LazyInstatiationSingletone getInstance() {
        if (instance == null) {
            instance = new LazyInstatiationSingletone();  // created only when needed
        }
        return instance;
    }

    public void showMessage() {
        System.out.println("Lazy Singleton instance working!");
    }

    public static void main(String[] args) {
        LazyInstatiationSingletone s1 = LazyInstatiationSingletone.getInstance();
        s1.showMessage();

        LazyInstatiationSingletone s2 = LazyInstatiationSingletone.getInstance();
        System.out.println(s1 == s2); // Output: true
    }
}
