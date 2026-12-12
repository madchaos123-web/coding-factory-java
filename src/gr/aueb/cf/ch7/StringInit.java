package gr.aueb.cf.ch7;

public class StringInit {
    static void main() {

        String s1 = "abc";
        String s2 = new String("abc");

        System.out.println(s1);
        System.out.printf("to string einai %s", s2);
    }
}