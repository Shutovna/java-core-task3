import java.util.HashMap;
import java.util.Map;

public class ElementCounter {

    public static <T> Map<T, Integer> countOccurrences(T[] array) {
        if (array == null) {
            return new HashMap<>();
        }

        Map<T, Integer> frequencyMap = new HashMap<>();
        for (T element : array) {
            frequencyMap.put(element, frequencyMap.getOrDefault(element, 0) + 1);
        }
        return frequencyMap;
    }
}