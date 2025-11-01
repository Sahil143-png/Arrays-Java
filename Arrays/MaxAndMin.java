package Arrays;

import java.util.Scanner;

public class MaxAndMin {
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
        int j=0;
        while(j<size){
            System.out.print(arr[j]);
            System.out.print(" ");
            j++;
        }
        int max=max(arr);
        int min=min(arr);
        System.out.println("");
        System.out.println("Maximum value of element in array is "+max);
        System.out.println("Minimun value of element in array is "+min);
    }
    public static int max(int[] arr) {
        int i = 0;
        int max=0;
        while (i < arr.length) {
            max=arr[0];
            if (arr[i]>max ){
                max=arr[i];
            }
            i++;
        }
        return max;
    }
    public static int min(int[] arr){
        int i=0;
        int min=0;
        while(i<arr.length){
            min=arr[0];
            if(arr[i]<min){
                min=arr[i];
            }
            i++;
        }
        return min;
    }
}
