package Java8;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamApiTutorial {
    public static void main(String[] args) {
        int[] prices = {200, 520, 100, 3000, 750, 1500};

        // Convert int[] to List<Integer>
        List<Integer> priceList = new ArrayList<>(Arrays.stream(prices).boxed().toList());

        // Filter Expensive: price > 1000
        List<Integer> expensive = priceList.stream()
                .filter(price -> price > 1000)
                .collect(Collectors.toList());

        // Filter Moderate: 500 < price <= 1000
        List<Integer> moderate = priceList.stream()
                .filter(price -> price > 500 && price <= 1000)
                .collect(Collectors.toList());

        // Filter Cheap: price <= 500
        List<Integer> cheap = priceList.stream()
                .filter(price -> price <= 500)
                .collect(Collectors.toList());

        System.out.println("💰 Expensive items: " + expensive);
        System.out.println("🛒 Moderate items: " + moderate);
        System.out.println("🎁 Cheap items: " + cheap);
    }
}
