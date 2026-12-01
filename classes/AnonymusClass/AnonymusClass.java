package classes.AnonymusClass;
public class AnonymusClass {
        public static void main(String[] args) {
            // Anonymus class = A class that doesn't have a name. Cannot be reused.
            // ass custom behavior without having to create a new class
            // often used for one time uses(TimerTask, Runnable, callbacks)

            Dog dog1 = new Dog();
            Dog dog2 = new Dog(){ // Anonymus Class
                @Override 
                void speak(){
                    System.out.println("Scooby Doo says *Ruh Roh*");
                }
            };
            dog1.speak();
            dog2.speak();
        }
}
