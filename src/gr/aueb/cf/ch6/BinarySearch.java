package gr.aueb.cf.ch6;

public class BinarySearch {
    public static void main(String[] args) {

    }
    static int binarySearch(int[] arr,int element,int low,int high){
        if (arr==null||low<0||high<0||low>high||high>arr.length -1) return -1;
        int mid = (low +high)/2;
        if (arr[mid]==element) return mid;
        else if (arr[mid]>element) return binarySearch(arr,element,low,mid-1);
        else return binarySearch(arr,element,mid+1,high);


    }
}
