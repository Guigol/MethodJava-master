package Object2.Object2.demo;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class ObjectToUrlParams {

    // Function to convert a map into a URL query string
    public static String objectToUrlParams(Map<String, Object> params) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, Object> entry : params.entrySet()) {
            if (sb.length() > 0) {
                sb.append("&");
            }
            String key = URLEncoder.encode(entry.getKey(), StandardCharsets.UTF_8);
            String value = URLEncoder.encode(String.valueOf(entry.getValue()), StandardCharsets.UTF_8);
            sb.append(key).append("=").append(value);
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        // Use case: Constructing a search URL
        Map<String, Object> searchParams = Map.of(
                "query", "laptop",
                "maxPrice", 1000,
                "brand", "Dell",
                "inStock", true
        );

        System.out.println(objectToUrlParams(searchParams));
        // Output: query=laptop&maxPrice=1000&brand=Dell&inStock=true
    }
}
