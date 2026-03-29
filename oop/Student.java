package collections.oop;

public class Student {
    private String name;
    private int age;

    public Student() {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if  (age < 0) {
            System.out.println("tuổi không được âm");
            return;
        }
        this.age = age;
    }
}
