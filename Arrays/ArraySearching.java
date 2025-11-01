package Arrays;

import java.util.Scanner;

public class ArraySearching {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {98, 97, 34, 56, 25};
        System.out.println("Enter the number to be searched :-");
        int num = sc.nextInt();
        int index = arr.length;
        boolean isFound = isFound(arr, num);
        if (isFound) {
            System.out.println("Number is found ");
        } else {
            System.out.println("Number is not found");
        }
    }
    public static boolean isFound(int[] arr, int num) {
        int index = 0;
        while (index < arr.length) {
            if (arr[index] == num) {
                return true;
            }
            index++;
        }
        return false;
    }
}
