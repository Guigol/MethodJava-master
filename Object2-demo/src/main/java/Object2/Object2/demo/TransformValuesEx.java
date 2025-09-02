package Object2.Object2.demo;

import java.util.*;
import java.util.function.Function;

public class TransformValuesEx {

    // Function to transform values of a map using a given function
    public static <K, V, R> Map<K, R> transformValues(Map<K, V> map, Function<V, R> transformer) {
        Map<K, R> result = new HashMap<>();
        for (Map.Entry<K, V> entry : map.entrySet()) {
            result.put(entry.getKey(), transformer.apply(entry.getValue()));
        }
        return result;
    }

    public static void main(String[] args) {
        // Use case: Converting prices from euros to dollars
        Map<String, Integer> pricesInEuros = Map.of(
                "book", 20,
                "pen", 5,
                "notebook", 10
        );

        Function<Integer, Double> toDollars = euros -> euros * 1.1;

        System.out.println(transformValues(pricesInEuros, toDollars));
        // {book=22.0, pen=5.5, notebook=11.0}
    }
}
