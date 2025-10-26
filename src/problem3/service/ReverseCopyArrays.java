package problem3.service;

public class ReverseCopyArrays {
    public int[] reverseAndCombine(int[] input1, int[] input2){
        int[] response = null;
        if(input1 != null && input2 !=null){
            response = new int[input1.length + input2.length];
            int[] temp1 = getReverseArray(input2);
            int[] temp2 = getReverseArray(input1);
            int index = 0;
            for (int i = 0; i < temp1.length; i++) {
                response[index] = temp1[i];
                index++;
            }
            for (int i = 0; i < temp2.length; i++) {
                response[index] = temp2[i];
                index++;
            }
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
