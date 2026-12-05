package fundamentals.enums;

import java.util.Scanner;

public class EnumsDemo {
    public static void main(String[] args) {
        /* Enums = (Enumerations) A specioal kind of class that 
        represents a fixed set of constants
        They improve code readability and are easy to maintain
        More efficient with switches when comparing Strings. */
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a day of the week: ");
        String response = scanner.nextLine().toUpperCase();
        
        try{
                Day day = Day.valueOf(response);

        switch(day)
        {
            case MONDAY,
                 SUNDAY,
                 TUESDAY,
                 WEDNESDAY,
                 THURSDAY,
                 FRIDAY -> System.out.println("it is a weekday");
            case SATURDAY -> System.out.println("It is the weekend");
            
        }
        }
        catch(IllegalArgumentException e)
    {
        System.out.println("Please enter a valid day");
    }
        
    }
}
