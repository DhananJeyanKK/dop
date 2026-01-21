package dop.record;

import java.util.List;

//record can't extend - It can only implement interfaces
//Records immutability to be taken care.
public record Person(String firstname, String lastname, List<String> petNames) {
    public Person{
        petNames = List.copyOf(petNames);
        //makes a copy if the given argument is not the immutable list
        //otherwise, returns same reference
    }
}
