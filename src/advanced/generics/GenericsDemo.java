package advanced.generics;

import java.util.ArrayList;

public class GenericsDemo {
    public static void main(String[] args) {
        /*
         * Generics = A concept where you acan write a class, interface or method
         * that is compatible wirh different data types.
         * <T, U> type parameter (placeholder that gets replaced with a real type)
         * <String> type argument (specifies the type)
         */

        Product<String, Double> product = new Product<>("apple", 0.50);
        Product<String, Integer> product2 = new Product<>("apple", 15);
        System.out.println(product.getItem());
        Box<Integer> box = new Box<>();

        box.setItem(3);

        System.out.println(box.getItem());
        System.out.println(product.getPrice());
        System.out.println(product2.getPrice());
    }
}
