package org.tharmony.algorithm.inter;

import org.tharmony.algorithm.utils.Utils;

import java.util.Arrays;
import java.util.stream.Stream;

public class Int1 {

    public static void main(String[] args) {
        if ("A" == "A") {
            System.out.println(true);
        }

/*        if ("A" == 'A') {
            System.out.println(false);
        }*/

        String a = "A";
        String b = new String("A");
        if (a != b) {
            System.out.println("=> " + true);
        }

        final StringBuilder sb = new StringBuilder("A");
        //sb.concat("A"); This method don't exists
        sb.append("A");
        sb.append("b");
        System.out.println(sb.toString());

        //sb = new StringBuilder("B");  can not assign a value to a final variable

        //It has identity, accumulator and combiner. : .reduce(0, (subtotal, element) -> subtotal + element);  and can be refactored to:
        //0 is the identify of initial or default value for the reduce operation
        Integer reduce = Stream.of(2, 3, 4).reduce(0, Integer::sum);
        System.out.println(reduce);


        String strReduce = Stream.of("H","e","l","l","o").reduce("", (word, next) -> word + next);
        String strReduce2 = Stream.of("H","e","l","l","o").reduce("", String::join);

        Utils.println("1_ " + strReduce);
        Utils.println("2_ " + strReduce2);


/*      It don't work because the compiler don't know how to interpret the user parameter
        List<User> users = Arrays.asList(new User("John", 30), new User("Julie", 35));
        int computedAges =
                users.stream().reduce(0, (partialAgeResult, user) -> partialAgeResult + user.getAge());
*/
        /*
        int result = users.stream()
                .reduce(0, (partialAgeResult, user) -> partialAgeResult + user.getAge(), Integer::sum);
        */

        Demo d = new Demo("Tons");
        Demo d2 = new Demo("Tons");

        isEquals(d, d2);

        Demo d3 = new Demo("Heyy");

        isEquals(d, d3);


    }

    private static void isEquals(Demo d, Demo d2) {
        if(d.equals(d2)) {
            Utils.println("Equals!!");
        } else {
            Utils.println("NOT Equals!!");
        }
    }
}
