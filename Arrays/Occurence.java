package Arrays;

import java.util.Scanner;

public class Occurence {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the number of elements :");
            int size = sc.nextInt();
            int[] arr = new int[size];
            int i = 0;
            System.out.println("Please enter elements in array :-");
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
            System.out.println("");
            System.out.println("Now Enter the number you want to find :-");
            int num = sc.nextInt();
            int NoOfOccurences = NoOfOccurences(arr, num);
            System.out.println("Occurence of element " + num + " is " + NoOfOccurences);
        }
        public static int NoOfOccurences(int[] arr,int num){
            int count=0;
            int i=0;
            while(i<arr.length){
                if(arr[i]==num){
                    count++;
                }
                i++;
            }
            return count;
        }
}
