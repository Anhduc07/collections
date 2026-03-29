package collections.oop;

public class Age {
    public static void main (String args){
        Student s = new Student();

        s.setName("Anh");
        s.setAge(20);

        s.setAge(-5);

        System.out.println(s.getName());
        System.out.println(s.getAge());
    }
}
