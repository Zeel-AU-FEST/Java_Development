package Java8;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

public class functionInterface {
    public static void main(String[] args) {
        int[] prices = {200, 520, 100, 3000, 750, 1500};
        List<Integer> priceList = new ArrayList<>(Arrays.stream(prices).boxed().toList());


        Function<Integer, String> priceClassifier = price -> {
            if (price > 1000) return "Expensive";
            else if (price > 500) return "Moderate";
            else return "Cheap";
        };

        // Add a function to append a tag to classification (e.g., [Tag]: classification)
        Function<String, String> addTag = category -> "[Category]: " + category;

        // Compose both functions: First classify price, then tag it
        Function<Integer, String> classifyAndTag = priceClassifier.andThen(addTag);

        // Output each price and its category
        for (Integer price : priceList) {
            System.out.println("Price: ₹" + price + " → " + classifyAndTag.apply(price));
        }
    }
}
