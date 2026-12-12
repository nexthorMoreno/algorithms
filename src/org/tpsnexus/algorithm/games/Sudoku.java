package org.tpsnexus.algorithm.games;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Sudoku {
    static String[][] sudoku = new String[9][9];
    static String[][] cuadrant = new String[3][3];
    static String[] rowContent = new String[9];
    static boolean isLegal = false;

    public static String SudokuQuadrantChecker(String[] strArr) {

        for(String row : strArr) {
            print(row);
        }
        print("---------");

        sudoku = fillGamePanel(strArr);

        validate(sudoku);


        //getRanges();

        int rowCounter = 0;
        int colCounter = 0;
        int cuadrantCounter = 0;
        StringBuilder invalidQuadrants = new StringBuilder();
        print("");

        for(int row = 0; row < sudoku.length; row++) {
            cuadrantCounter++;
            print("C Counter: " + cuadrantCounter);
            if(isRequiredMod(row)) {
                print2("ROW: " + rowCounter + "," + (row+1) + " ");
                //getCuadrantByRange(rowCounter, (row+1));

                for(int col= 0; col < sudoku.length; col++) {
                    if(isRequiredMod(col)) {
                        //print2("CALL: " + rowCounter + "," + (row+1) + " ");
                        //print("Col: " + colCounter + "," + (col+1) + " ");
                        List<Integer> cuadrant = getCuadrantByRange(rowCounter, (row+1), colCounter, (col+1));
                        if(cuadrant.stream().distinct().reduce(0, Integer::sum)!= 45) {
                            print("Invalid!!!!");
                            invalidQuadrants.append(cuadrantCounter).append(",");
                        }
                        colCounter+=3;
                    }
                }
                colCounter = 0;
                print("");
                rowCounter+=3;
            }

        }

        print("" + invalidQuadrants.subSequence(0, invalidQuadrants.lastIndexOf(",")));


        return ""; //invalidQuadrants.replace((invalidQuadrants.length()-1), invalidQuadrants.length(), "");
    }

    public static String[][] fillGamePanel(String[] strArr) {
        for(int row= 0; row<sudoku.length; row++) {
            rowContent = strArr[row].split(",");
            for(int col= 0; col<sudoku.length; col++) {
                sudoku[row][col] = rowContent[col].replace("(", "").replace(")", "");
                print2(sudoku[row][col]);
            }
        }
        return sudoku;
    }

    public static String validate(String[][] sudoku) {
        outloop:
        for(int row = 0 ; row < sudoku.length ; row++) {
            for(int col = 0 ; col < sudoku.length ; col++) {
                if(sudoku[row][col].equals("x")) {
                    isLegal = false;
                    break outloop;
                }
            }
        }
        print("Is legal: " + isLegal);
        return "1,2";
    }

    public static boolean isRequiredMod(int row) {
        return (row+1) %3 == 0 || (row+1) %6 == 0 || (row+1) %9 == 0;
    }

    public static List<Integer> getCuadrantByRange(int rowStart, int rowEnd, int colStart, int colEnd) {
        List<Integer> cuadrant = new ArrayList<>();
        print("INPUT: " + rowStart + " " +  rowEnd + " " + colStart + " " + colEnd);

        for(int row = rowStart; row < rowEnd; row++) {
            for(int col = colStart; col < colEnd; col++) {
                print("CELL " + sudoku[row][col]);
                print("CELL " + (!sudoku[row][col].equals("x")));

                if(!sudoku[row][col].equals("x")) {
                    print("ROW CONTENT: " + Integer.parseInt(sudoku[row][col]));
                    int cuadrantItem = Integer.parseInt(sudoku[row][col]);
                    print2("POS " + sudoku[row][col] + " ");
                    cuadrant.add(cuadrantItem);
                    print2("POS " + sudoku[row][col] + " ");
                }
            }
        }

        print("");
        return cuadrant;
    }

    public static void main (String[] args) {
        // keep this function call here
        Scanner s = new Scanner(System.in);
        //System.out.print(SudokuQuadrantChecker(s.nextLine()));
    }

    public static void print(String text) {
        System.out.println(text);
    }

    public static void print2(String text) {
        System.out.print(text);
    }


}