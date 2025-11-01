package Arrays;

import java.util.Scanner;

public class Sorted {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements :");
        int size = sc.nextInt();
        int[] arr = new int[size];
        int i = 0;
        System.out.println("Please enter elemnts in array :-");
        while (i < size) {
            arr[i] = sc.nextInt();
            i++;
        }
        System.out.println("Array is :-");
        int j = 0;
        while (j < size) {
            System.out.print(arr[j]);
            System.out.print(" ");
            j++;
        }
        boolean isInc = isIncreasing(arr);
        boolean isDec = isDecreasing(arr);
        if(isInc || isDec){
            System.out.println("Array is sorted ");
        }
        else{
            System.out.println("Array is not sorted ");
        }
    }

    public static boolean isIncreasing(int[] arr) {
        int i = 1;
        while (i <(arr.length)) {
            if (arr[i]>arr[i-1]) {
                return false;
            }
            i++;
        }
        return true;
    }
    public static boolean isDecreasing(int[] arr){
        int i=1;
        while(i<(arr.length)){
            if(arr[i]>arr[i-1]){
                return false;
            }
            i++;
        }
        return true;
    }
}
