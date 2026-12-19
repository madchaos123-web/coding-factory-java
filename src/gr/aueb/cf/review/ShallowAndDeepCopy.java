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
    public static int[][] deepCopy(int[][] arr) {
        int[][] destinationArr = new int[arr.length][];

        for (int i = 0; i < arr.length; i++) {
            destinationArr[i] = new int[arr[i].length];
            for (int j = 0; j < arr[i].length; j++) {
                destinationArr[i][j] = arr[i][j];
            }
        }
        return destinationArr;
    }

    public static int[][] shallowCopy(int[][] arr) {
        int[][] destinationArr = new int[arr.length][];

        for (int i = 0; i < arr.length; i++) {
            destinationArr[i] = arr[i];
        }
        return destinationArr;
    }
}

