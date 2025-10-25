package problem2.service;

public class SecondBiggestInteger {
    public Integer findSecondBiggestAtEvenIndex(int[] inputArray){
        Integer response = null;

        int duplicateCount = 0;
        if(inputArray != null){
            if(inputArray.length > 2) {
                int lastBiggest = inputArray[0];
                int secondLastBiggest = inputArray[0];
                for (int i = 0; i < inputArray.length; i++) {
                    if (i % 2 == 0) {
                        if(inputArray[i] >= lastBiggest){
                            if(secondLastBiggest == lastBiggest){
                                duplicateCount++;
                            }
                            secondLastBiggest = lastBiggest;
                            lastBiggest = inputArray[i];
                        }
                    }
                }
                int evenIndexCount = 0;
                if(inputArray.length % 2 == 0){
                    evenIndexCount = inputArray.length / 2;
                }else{
                    evenIndexCount = inputArray.length / 2 + 1;
                }
                if(duplicateCount == evenIndexCount && secondLastBiggest == lastBiggest ){
                    response = Integer.MIN_VALUE;// to handle duplicates
                }else{
                    response = secondLastBiggest;
                }

            }
        }
        return response;
    }
}
