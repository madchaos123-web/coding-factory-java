package gr.aueb.cf.ch7;

public class StrEqualsAndCompare {
    public static void main(String[] args) {

        String s1 = "Hello";
        String s2 = "Hell";

        System.out.println(s1.equals(s2));
        System.out.println(s1.equalsIgnoreCase(s2));
        System.out.println(s1.compareTo(s2));

        if (s1.compareTo(s2) > 0){
            System.out.println(s1 + " is greater than " + s2);
        } else if (s1.compareTo(s2) < 0){
            System.out.println(s1 + " is less than " + s2);
        }  else {
            System.out.println(s1 + " is equal to " + s2);
        }
    }
}
