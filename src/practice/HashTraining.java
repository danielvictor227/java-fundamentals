package practice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class HashTraining {
    public static void main(String[] args) {
        ArrayList<String> cart = new ArrayList<>();
        cart.add("rice");
        cart.add("beans");
        cart.add("milk");
        cart.add("rice");
        cart.add("bread");
        cart.add("milk");
        cart.add("rice");

        System.out.println("Cart size: " + cart.size());
        System.out.println("First item: " + cart.get(0));
        System.out.println("Last item: " + cart.get(cart.size() - 1));

        boolean hasCoffee = false;

        for (String item : cart) {
            if (item.toLowerCase().equals("coffee")) {
                System.out.println("The cart contains coffee");
                hasCoffee = true;
            }
        }
        if (hasCoffee == false) {
            System.out.println("The cart does not contain coffee");
        }

        System.out.println(cart.contains("Coffee") ? "The cart contains coffee" : "The cart does not contain coffee");
        System.out.println("Position of the first milk: " + cart.get(cart.indexOf("milk")));
        System.out.println("Removed: " + cart.remove(3));

        System.out.println(cart.remove("bread"));
        System.out.println(cart.remove("coffee"));
        System.out.println(cart);

        HashMap<String, Double> prices = new HashMap<>();
        prices.put("rice", 25.90);
        prices.put("beans", 8.50);
        prices.put("milk", 4.99);
        prices.put("bread", 0.75);

        System.out.println(prices.get("milk"));
        System.out.println(prices.put("milk", 5.49));
        System.out.println(prices.getOrDefault("milk", 2.00));

        System.out.println(prices.get("coffee"));
        System.out.println(prices.getOrDefault("coffee", 0.00));
        System.out.println("Has beans: " + prices.containsKey("beans"));

        double total = 0;

        for (double price : prices.values()) {
            total += price;
        }
        System.out.println(total);

        HashMap<String, Integer> count = new HashMap<>();
        for (String item : cart) {
            count.put(item, count.getOrDefault(item, 0) + 1);
        }
        System.out.println(count);

        HashSet<String> unique = new HashSet<>(cart);
        System.out.println("Distinct items: " + unique.size());
        System.out.println(unique.add("coffee"));
        System.out.println(unique.add("rice"));
        System.out.println(unique.add("rice"));
        System.out.println(unique.add("rice"));
        System.out.println("Size after additions: " + unique.size());
        unique.remove("coffee");
        System.out.println("Products in both unique and prices:");
        for (String product : prices.keySet()) {
            if (unique.contains(product)) {
                System.out.print("Product: " + product);
                System.out.println();
            }
        }
    }
}