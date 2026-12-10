package advanced.collections;

import java.util.HashMap;

public class Hashmaps {
    public static void main(String[] args) {
        /*
         * HashMap = A data structure that stores key-value pairsHashMap = A data
         * structure that stores key-value pairs
         * keys are unique, but Values can be duplicated
         * Does not maintain any order, but is memory efficient
         * hashmap, <Key, Value>
         */

        HashMap<String, Double> map = new HashMap<>();

        map.put("apple", 0.50);
        map.put("orange", 0.75);
        map.put("banana", 0.25);
        map.put("orange", 1000000.00);
        map.put("coconut", 1.00);

        /* map.remove("apple"); */

o        /* System.out.println(map.get("apple")); */

        /*
         * System.out.println(map.containsKey("banana"));
         * System.out.println(map.containsKey("pineapple"));
         */

        /*
         * if(map.containsKey("pineapple"))
         * {
         * System.out.println(map.get("pineapple"));
         * }
         * else{
         * System.out.println("Key not found");
         * }
         */
        /* System.out.println(map.size()); */

        for(String key : map.keySet())
        {
            System.out.println(key + " : $" + map.get(key));
        }

    }
}
