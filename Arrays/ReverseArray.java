package Arrays;

import java.util.Scanner;

public class ReverseArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array :-");
        int size = sc.nextInt();
        int[] arr = new int[size];
        System.out.println("Enter the elements in array :-");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Elements in array are :-");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        int i=0;
        while(i<arr.length/2){
            int swap=arr[i];
            arr[i]=arr[(arr.length-1)-i];
            arr[(arr.length-1)-i]=swap;
            i++;
        }
        System.out.println(" ");
        System.out.println("Your Reversed array is :-");
        for(i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}