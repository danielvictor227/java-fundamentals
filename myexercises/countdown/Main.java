package myexercises.countdown;

import java.util.Scanner;
import java.util.Timer;
import java.util.TimerTask;

public class Main {
   
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Insert the number that you wanna start to count: ");
        int counter1 = scanner.nextInt();
        Timer timer = new Timer();
        TimerTask timertask = new TimerTask() {
            int counter = counter1;
            @Override
            public void run() {
                System.out.println(counter);
                System.out.println();
                counter--;
                if (counter <= 0) {
                    System.out.println("Task Complete");
                    timer.cancel();
                     scanner.close();
                }
            }
            
        };
        timer.schedule(timertask,0, 1000);
    }
       
}
