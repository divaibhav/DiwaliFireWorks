package problem3.service;

public class ReverseCopyArrays {
    public int[] reverseAndCombine(int[] input1, int[] input2){
        int[] response = null;
        if(input1 != null && input2 !=null){
            response = new int[input1.length + input2.length];

        }
        return response;
    }

    private int[] getReverseArray(int[] input) {
        int[] response = new int[input.length];
        int index = 0;
        for (int i = input.length - 1; i >= 0; i--) {
            response[index] = input[i];
            index++;
        }
        return response;
    }
}
