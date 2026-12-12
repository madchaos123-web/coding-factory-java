package gr.aueb.cf.ch7;

public class StrTraverse {
    static void main() {

        String s1 = "sadsasdadsasdads00000";

        for (int i = 0; i < s1.length(); i++)
            System.out.print(s1.charAt(i));

        System.out.println();

        for (int i = 0; i < s1.length(); i++)
            System.out.print(s1.substring(i, i + 1));
    }
}
