import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class WordFrequency {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter text:");
        String text = sc.nextLine().toLowerCase();

        String[] words = text.split("[^a-z0-9']+");

        Map<String, Integer> frequency =
            new LinkedHashMap<>();

        for (String word : words) {
            if (!word.isEmpty()) {
                frequency.put(
                    word,
                    frequency.getOrDefault(word, 0) + 1
                );
            }
        }

        System.out.println("Word Frequencies:");

        for (Map.Entry<String, Integer> entry :
                frequency.entrySet()) {
            System.out.println(
                entry.getKey() + " : " + entry.getValue()
            );
        }

        sc.close();
    }
}