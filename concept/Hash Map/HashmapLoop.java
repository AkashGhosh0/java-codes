import java.util.*;

public class HashmapLoop {
    
    public static void main(String[] args) {
        
        // int arr[] = {1, 2, 3, 4, 5};

        // for( int val : arr) {
        //     System.out.print(val + " "); // in this loop we are printing the values of the array, without using an index
        //}

        // Map.Entry<Integer, Integer> e : Map.entrySet()
        
        HashMap<String, Integer> map = new HashMap <>();

        map.put("India", 120);
        map.put("US", 30);
        map.put("China", 150);

        for (Map.Entry<String, Integer> e : map.entrySet()){
            System.out.println(e.getKey());
            System.out.println(e.getValue());
        }

        // Using forEach with lambda expression
        map.forEach((key, value) -> {
            System.out.println("Key: " + key + ", Value: " + value);
        });

        // Using keySet to iterate over keys
        Set<String> keys = map.keySet();
        for (String key : keys) {
            System.out.println("Key: " + key + ", Value: " + map.get(key));
        }
    }
}
