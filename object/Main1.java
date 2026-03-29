package collections.object;

public class Main1 {
    public static void main(String[]args){
        Object1 obj = new Object1("lam", "anh","1");

        Employee  emp = new Employee();
        emp.setId("hja");
        System.out.println(emp.toString());

        Object1 obj2 = new Object1("klak", "hahd", "12");

        System.out.println(obj);
        System.out.println("haha");
        System.out.println(obj2);
    }
}
