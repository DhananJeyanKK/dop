package dop.patternmatching;

import java.util.stream.Stream;

public class PatternMatchingType {

    public static String getType(Object instance){
        return switch (instance) {
            case String str -> "got a String" + str;
            case long l when l > 5L -> "got a long greater than 5 value" + l;
            case Long l -> "got a long less than 5 value" + l;
            case double d -> "got a double" + d;
            default -> "got a non matching value";
        };
    }

    static void main() {
        Stream.of("Ajay", 9L, 9, 4L, 10.454).map(PatternMatchingType::getType).forEach(System.out::println);
    }
}
