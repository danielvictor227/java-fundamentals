package oop.abstraction;

public abstract class Shape {
    abstract double area(); // ABSTRACT

    void display() // concrete method
    {
        System.out.println("This is a shape");
    }
}
