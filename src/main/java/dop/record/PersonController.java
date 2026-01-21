package dop.record;

import java.util.ArrayList;
import java.util.List;

public class PersonController {

    static void main() {

        List<String> list = new ArrayList<>();
        list.add("Donny");

        Person person = new Person("Dhanan", "Jeyan", list);
        Person person2 = new Person("Dhanan", "Jeyan", List.of("Donny"));
        System.out.println(person);
       // person.petNames().add("Adding another element"); // this is allowing mutation
        //System.out.println(person); // Hence you have to be carefull when passing list, String builder. - You can fix this using compact constructor.
       // person2.petNames().add("Adding another element"); // this is not allowing mutation because List.of is unmutable list
       // System.out.println(person2);
                System.out.println(person == person2); // different memory address hence false.
        System.out.println(person.equals(person2));
        System.out.println(person.hashCode());
        System.out.println(person2.hashCode());
    }

}
