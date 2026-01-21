package dop.patternmatching;


import java.util.stream.Stream;

public class PatternMatcher {

//    public static String getGrade(int score){
//
//        String grade  = "";
//        //Switch statement has flaws
//        //Needs a break, error prone, A bit verbose, Forces mutation of grade String field.
         //When there is no default method it doesnt complain
//        switch (Math.min(score/10, 10)) {
//            case 10:
//                grade = "A";
//                break;
//            case 9:
//                grade = "A";
//                break;
//            case 8:
//                grade = "B";
//                break;
//            case 7:
//                grade = "C";
//                break;
//            case 6:
//                grade = "D";
//                break;
//            default:
//                grade = "F";
//        }
//
//
//
//        return grade;
//    }


    public static String getGrade(int score) {
        //Switch as expression, When there is no default it throws exception meaning no matching value found
        //case with multiple case labels.
        return
                switch (Math.min(score / 10, 10)) {
                    case 10, 9 -> "A";
                    case 8 -> "B";
                    case 7 -> "C";
                    case 6 -> "D";
                    default -> "F";
                };
    }


    static void main() {
        Stream.of(99,88,77,66,45,30,19).map(PatternMatcher::getGrade).forEach(System.out::println);
    }
}
