package Arrays;

import java.util.Scanner;

public class ArraySumAverage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements :");
        int size = sc.nextInt();
        int[] nums = new int[size];
        int i = 0;
        System.out.println("Please enter elemnts in array :-");
        while (i < size) {
            nums[i] = sc.nextInt();
            i++;
        }
        System.out.println("Array is :-");
        int j=0;
        while(j<size){
            System.out.print(nums[j]);
            System.out.print(" ");
            j++;
        }
        int sum=sum(nums);
        int average=average(nums);
        System.out.println(" ");
        System.out.println("Sum is "+sum);
        System.out.println("Average is "+average);
        }
    public static int sum(int nums[]){
        int sum=0;
        int i=0;
        int size=nums.length;
        for(i=0;i<size;i++){
            sum=sum+nums[i];
        }
        return sum;
    }
    public static int average(int nums[]){
        int sum=sum(nums); // Calling sum method in average functions
        return sum/nums.length;
    }
    }
