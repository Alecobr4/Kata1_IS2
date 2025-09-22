package software.ulpgc.kata1;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Person person = new Person("Ale", LocalDate.of(2004,11,23));
        System.out.println(person);
    }
}
