package Hashmap_op;
import java.util.HashMap;

public class Hashmap_Ex {
    public static void main(String[] args) {
        HashMap<String, String> map = new HashMap<>();

        map.put("Bob", "Developer");
        map.put("Alice", "Designer");
        map.put("Charlie", "Manager");

        String key = "Bob";
        int capacity = 16; // Default initial capacity of HashMap is 16

       
        int hash = key.hashCode();
        System.out.println("HashCode of key '" + key + "' = " + hash);

        
        int index = Math.abs(hash % capacity);
        System.out.println("Bucket index for key '" + key + "' = " + index);

       
        String value = map.get(key);
        System.out.println("Value retrieved from HashMap = " + value);

        // Step 4: Show entire map
        System.out.println("\nComplete HashMap: " + map);
    }
}
