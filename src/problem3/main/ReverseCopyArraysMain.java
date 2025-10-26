package problem3.main;

import problem3.service.ReverseCopyArrays;

import java.util.Arrays;

public class ReverseCopyArraysMain {
    public static void main(String[] args) {
        ReverseCopyArrays object = new ReverseCopyArrays();
        int[][] input1 = {
                {1, 2, 3, 4},
                {10, 20, 30},
                {100},
                {5, 10, 15, 20, 25},
                {},
                {7, 8},
                {5, 10, 15, 20, 25}
        };
        int[][] input2 = {
                {5, 6, 7},
                {40, 50},
                {200, 300, 400},
                {2, 4, 6},
                {1, 2, 3},
                {},
                null
        };
        for (int i = 0; i < input1.length; i++) {
            int[] reversedAndCombine = object.reverseAndCombine(input1[i], input2[i]);
            if (reversedAndCombine != null) {
                System.out.println(Arrays.toString(reversedAndCombine));
            }else {
                System.out.println("Any one of the array is null");
            }
        }
    }
}
