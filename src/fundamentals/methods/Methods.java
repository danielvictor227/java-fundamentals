package fundamentals.methods;

public class Methods {
    public static void main(String[] args) {
        // method = a block of reusable code that is executed when called ()
        // D.R.Y - DON'T REPEAT YOURSELF

        String name = "Patrick";
        int age = 20;

        happyBirthday(name,age);
    }
    static void happyBirthday(String birthday, int age){
        System.out.printf("Happy Birthday to %s!\n", birthday);
        System.out.println("Happy Birthday dear You!");
        System.out.printf("You are %d years old!\n", age);
        System.out.println("Happy Birthday dear You!\n");
    }
}
