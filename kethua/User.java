package collections.kethua;

public class User {

    private String name;
    private String email;

    public String getName() {
        return name;
    }



    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public User(String name, String email) {
        this.name = name;
        this.email = email;
    }

    protected void display(){
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
    }

    private void hienthi(){
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);

    }

}
