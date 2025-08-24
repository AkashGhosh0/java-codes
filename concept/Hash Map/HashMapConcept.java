import java.util.*;

public class HashMapConcept{
    public static void main(String []args){
        //counttry(key), population(value)
        HashMap<String, Integer> map = new HashMap <>();

        //insertion
        map.put("India", 120);
        map.put("US", 30);
        map.put("China", 150);

        System.out.println(map);

        map.put("China", 180); //update value for China
        System.out.println(map);

        //Search 
        if(map.containsKey("India")){
            System.out.println("India is present in the map");
        } else {
            System.out.println("India is not present in the map");
        }

        System.out.println(map.get("China")); //get value for China
        System.out.println(map.get("Japan")); //get value for Japan (not present)

        //Deletion
        map.remove("US"); //remove US from the map

    }
}