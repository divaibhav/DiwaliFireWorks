package problem2.main;

import problem2.service.SecondBiggestInteger;



public class SecondBiggestIntegerMain {
    public static void main(String[] args) {
        SecondBiggestInteger object = new SecondBiggestInteger();
        int[][] inputArrays = {
                null,
                {45, 23, 67, 12, 89, 34, 56, 78},
                {10, 5, 20, 15, 30, 25},
                {100, 50, 100, 60, 80, 70},
                {7, 3, 9, 5},
                {15, 20, 15, 10, 15, 30},
                {50}
        };
        for (int[] inputArray : inputArrays) {
            Integer result = object.findSecondBiggestAtEvenIndex(inputArray);
            if(result != null){
                if(result != Integer.MIN_VALUE){
                    System.out.println("Second Biggest at Even Index: " + result );
                }else {
                    System.out.println("Not enough distinct values at even indices");
                }
            }else {
                System.out.println("Not enough elements at even indices");
            }
        }
    }


}
