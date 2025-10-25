package problem1.main;

import problem1.service.CapitalLetter;

public class CapitalLetterMain {
    public static void main(String[] args) {
        CapitalLetter capitalLetter = new CapitalLetter();
        String[] strings = {null, "","hello World Programming", "Java123Code456", "ABC", "programming123", "Testing"};
        for (String input : strings) {
            String result = capitalLetter.findFirstAndLastCapital(input);
            if(result != null){
                if(result.length() == 2){
                    System.out.println("First Capital Letter: " + result.charAt(0));
                    System.out.println("Last Capital Letter: " + result.charAt(1));
                }else {
                    System.out.println("First Capital Letter: " + result.charAt(0));
                    System.out.println("Last Capital Letter: " + result.charAt(0));

                }
            } else {
                System.out.println("No capital letters found");
            }
        }
    }
}
