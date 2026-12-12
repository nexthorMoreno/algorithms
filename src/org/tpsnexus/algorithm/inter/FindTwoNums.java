package org.tpsnexus.algorithm.inter;

import java.util.Arrays;
import java.util.stream.Collectors;

/**
 * [1,22,323,4,5,6] -> 23 -> [x,y] -> x + y = 23
 * 22 -> [-1 . -1]
 * [1,4,6,7] -> 5 -> [1,4]
 * 6 -> [-1 , -1]
 */
public class FindTwoNums {

    public static void main(String[] args) {
        int[] numbers = {1, 22, 323, 4, 5, 6};
        FindTwoNums ftn = new FindTwoNums();
        System.out.println("RETURN: " + Arrays
                .stream(ftn.findTwoNums(numbers, 1536))
                .mapToObj(String::valueOf)
                .collect(Collectors.joining("")));
    }

    public int[] findTwoNums(int[] numbers, int target) {
        Arrays.sort(numbers);

        System.out.println(Arrays.stream(numbers).mapToObj(String::valueOf).collect(Collectors.joining(" ")));

        if (numbers.length <= 1) {
            return new int[]{-1, -1};
        }

        for (int i = 0; i < numbers.length; i++) {
            for (int j = numbers.length - 1; j > 0; j--) {
                System.out.println("COMPARING " + numbers[i] + " WITH " + numbers[j]);

                if ((numbers[i] + numbers[j]) == target) {
                    System.out.println("Finished!!!!");
                    return new int[]{numbers[i] + numbers[j]};
                }
            }
        }

        return new int[]{-1, -1};
    }

}
