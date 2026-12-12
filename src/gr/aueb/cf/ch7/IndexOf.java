package gr.aueb.cf.ch7;

public class IndexOf {
    static void main() {

        String s1 = "Hello";

        int position = s1.indexOf("o");
        System.out.println(position);

        String s2 = "java.txt";

        String extension = s2.substring(s2.lastIndexOf(".")+ 1);
        System.out.println(extension);
        String name = s2.substring(0,s2.lastIndexOf("."));
        System.out.println(name);

        //CharAt

        System.out.println(s1.charAt(1));

    }
}
