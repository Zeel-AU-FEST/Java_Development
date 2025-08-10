package Java8;

import java.util.Arrays;
import java.util.function.Predicate;

public class predicateTutorial {
    public static void main(String[] args) {
        int[] arr = {2, 52, 1, 3, 485, 3, 45};

        Predicate<Integer> isEven = num -> num % 2 == 0;

        System.out.println("Even numbers:");
        Arrays.stream(arr)
                .boxed() // Convert int to Integer for Predicate<Integer>
                .filter(isEven)
                .forEach(System.out::println);
    }
}
