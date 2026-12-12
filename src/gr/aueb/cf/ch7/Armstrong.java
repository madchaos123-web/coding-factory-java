package gr.aueb.cf.ch7;

public class Armstrong {
    public static void main(String[] args) {
        int number = 9474;
        System.out.println(isArmstrong(number));

    }

    public static boolean isArmstrong(int number) {
        int numberOfDigits = 0;
        int sum = 0;
        int temp = number;

        while (true){
            numberOfDigits++;
            temp = temp / 10;
            if (temp == 0){
                break;
            }
        }
        temp = number;

        while (temp != 0) {
            int power = 1;
           int digit = temp % 10;
            for (int i=0; i< numberOfDigits; i++){
                power *= digit;
            }
            sum =  sum + power;
            temp = temp / 10;
        }
        return number == sum;


    }
}
