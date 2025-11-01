package Arrays;

import java.util.Scanner;

public class Palindrome {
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
        System.out.println(" ");
        int count=0;
        for(i=0;i<arr.length/2;i++){
            if(arr[i]==arr[(arr.length-1-i)]){
                count++;
            }
        }
        if(count==arr.length/2){
            System.out.println("Array is Palindrome ");
        }

    }
}
