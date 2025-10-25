package problem1.service;

public class CapitalLetter {
    public String findFirstAndLastCapital(String input){
        String response = null;
        char temp;
        char capitalLetter = '\u0000';
        int count = 0;
        if(input != null) {
            for (int i = 0; i < input.length(); i++) {
                temp = input.charAt(i);
                if (Character.isAlphabetic(temp) && Character.isUpperCase(temp)) {
                    capitalLetter = temp;
                    count++;
                    if (response == null) {
                        response = "" + capitalLetter;
                    }
                }
            }
            if (count > 1) {
                response = response.concat("" + capitalLetter);
            }
        }

        return response;
    }
}
