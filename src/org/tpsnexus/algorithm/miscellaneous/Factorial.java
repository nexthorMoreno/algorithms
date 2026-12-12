package org.tpsnexus.algorithm.miscellaneous;

import java.util.stream.IntStream;

public class Factorial {

    public static void main(String[] args) {
        int n = 8;

        Factorial f = new Factorial();
        System.out.println("Recursive Factorial of " + n + " Is " + f.calculateRecursiveFactorial(n));
        System.out.println("Plain Factorial of " + n + " Is " + f.calculatePlainFactorial(n));
        System.out.println("Stream Factorial of " + n + " Is " + f.calculateWithStreamFactorial(n));
    }

    public static int calculateRecursiveFactorial(int n) {
        System.out.println("Current n: " + n);
        if (n <= 1) {
            return 1;
        } else {
            return n * calculateRecursiveFactorial(n -1);
        }
    }

    public static int calculatePlainFactorial(int n) {
        int factorial = 1;
        for (int i = 1; i <= n; i++) {
            factorial *= i;
        }
        return factorial;
    }

    public static int calculateWithStreamFactorial(int n) {
        if(n <= n) {
            return 1;
        } else {
            return IntStream.rangeClosed(2, n).reduce((x, y) -> x * y).getAsInt();
        }
    }

}
