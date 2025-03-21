import java.util.*;

public class FrequencyApp {

    public static void main(String[] args) {
        
        Map<String, Integer> map = new HashMap<>();

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("Enter the word:");
            String word = sc.nextLine();

            if (word.isEmpty()) {
                break;
            }
    
            if (map.containsKey(word)) {
                int key = map.get(word);
                map.remove(key);
                key++;
                map.put(word, key);
            } else {
                map.put(word, 1);
            }

    }
    for (Map.Entry<String, Integer> key : map.entrySet()) {
        System.out.println(key.getValue() + " " + key.getKey());
   }
}
}