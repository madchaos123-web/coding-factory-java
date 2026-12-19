package gr.aueb.cf.review;

public class ShallowAndDeepCopy {
    static void main() {


    }
    public static int[] deepCopy(int[] arr) {
        int[] destinationArr = new int[arr.length];

        for (int i = 0; i < arr.length; i++) {
            destinationArr[i] = arr[i];
        }
        return destinationArr;
    }

    public static String[] shallowCopy(String[] arr) {
        String[] destinationArr = new String[arr.length];

        for (int i = 0; i < arr.length; i++) {
            destinationArr[i] = arr[i];
        }
        return destinationArr;
    }
}

