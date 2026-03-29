package collections.oop;

public class Vehicle {

    protected static String brand = "Mercedes";

    protected String color = "Red";

    public Vehicle(String brand) {
        this.brand = brand;
    }
    public void honk() {
        System.out.println("Tuut, tuut!");
    }
}
