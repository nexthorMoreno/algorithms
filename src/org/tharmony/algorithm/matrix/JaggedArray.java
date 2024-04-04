package org.tharmony.algorithm.matrix;

/*
 * is an array of arrays.  Member arrays can have different sizes
 * */
public class JaggedArray {

    public static void main(String[] args) {
        int arr[][] = new int[2][];
        arr[0] = new int[4];
        arr[1] = new int[2];
        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                arr[i][j] = count++;
                System.out.print(/*"Pos:(" + i +"," + j  + "): " +*/ arr[i][j] + " ");
            }
            System.out.println();
        }
    }

}
