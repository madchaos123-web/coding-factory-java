package gr.aueb.cf.ch7;

public class Palindrome {
    static void main() {
        System.out.println(isPalindrome("anna"));
    }
    public static boolean isPalindrome(String str) {
        StringBuilder sb = new StringBuilder(str);
        String reversed = sb.reverse().toString();
        return str.equals(reversed);
    }
}
