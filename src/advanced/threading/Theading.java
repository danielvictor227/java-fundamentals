package advanced.threading;

import java.util.Scanner;

public class Theading {
    public static void main(String[] args) {
        /*
         * THREADING = Allows a program to run multiple taasks simultaneously
         * Helps improve performace with time-consuming operation
         * (File I/O, network communications, or any background tasks)
         */

        /* 
            How to create a Thread
            Option 1. Extend the Thead class (simpler)
            Option 2. Implement the Runnable interface (better) 
        */

        Scanner scanner = new Scanner(System.in);
        MyRunnable myRunnable = new MyRunnable();
        Thread thread = new Thread(myRunnable);
        thread.setDaemon(true);
        thread.start();
        
        System.out.println("You have 10 seconds to enter your name");
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        System.out.println("Hello " + name);


        scanner.close();
    }
}
