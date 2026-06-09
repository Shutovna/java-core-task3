import java.util.Map;

public class Main {
    public static void main(String[] args) {
        String[] words = {"apple", "banana", "apple", "orange", "banana", "apple"};
        Map<String, Integer> result = ElementCounter.countOccurrences(words);
        System.out.println(result); // {apple=3, banana=2, orange=1}
    }
}