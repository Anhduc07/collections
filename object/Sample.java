package collections.object;

import java.time.LocalDate;

public interface Sample {
    // constains filed
    String name ="ANh";

    // abstract method
    void getName();

    void getAge();

    // default method
    default void printName(){
        System.out.println(name);
    }

    //static method

    static String getCurentTime(){
        return String.valueOf(LocalDate.now());
    }

}
