package collections.object;

public class Object1 {
// field là thể hiện của stage
    private String Firstname; // field
    private String Lastname;

    private String id;


    public Object1(String firstname, String lastname, String id) {
        Firstname = firstname;
        Lastname = lastname;
        this.id = id;
    }

    public Object1() {
    }

    @Override
    public String toString() {
        return "Object1{" +
                "Firstname='" + Firstname + '\'' +
                ", Lastname='" + Lastname + '\'' +
                ", id='" + id + '\'' +
                '}';
    }

    public String getFirstname() {return Firstname;}

    public void setFirstname(String firstname) {Firstname = firstname;}

    public String getLastname() {return Lastname;}

    public void setLastname(String lastname) {Lastname = lastname;}

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    // 2 hành vi
     public void getSalary () {
         System.out.println("Working on Object1");

         System.out.println("do my homework");

         System.out.println("play football");

     }



// instance
}
