package gr.aueb.cf.ch7;

/**
 * make a method that takes as input a String
 * and char kai returns the number of times char
 * is in String
 */
public class LetterCount {

    public static void main(String[] args) {
        String s1 = "sakjsbdjlashdkdhgskdhddsjhsjhdjs";

        System.out.println(letterCount(s1,'d'));
    }

    public static int letterCount(String str, char c){
        int count = 0;
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == c){
                count++;
            }
        }
        return count;
    }
}
