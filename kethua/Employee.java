package collections.kethua;

public class Employee extends User {

    public Employee(String name, String email) {
        super(name, email);
    }

    public static void main (String[] args) {
        User a = new User("ANDHJF", "NAHFNKSF");
        System.out.println("EMAIL:" + a.getEmail());

        Employee e = new Employee("hahahsdv","jabidiaf");
        System.out.printf("EMAIL2:" + e.getEmail());

        e.display();
    }
}
