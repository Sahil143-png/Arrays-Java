package Arrays;

import java.util.Scanner;

public class DeletingFromArray {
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
        System.out.println("Enter the element to be delete :-");
        int element = sc.nextInt();
        int[] result = deleteElement(arr, element);
        int count = count(arr, element);
        System.out.println("New array after deletion ");
         for(i=0;i<(arr.length-count);i++){
             System.out.print(result[i]+" ");
         }
    }
    public static int[] deleteElement(int[] arr,int element){
        int count=0;
        for(int num : arr){  // for all elements belong to array put all in num
            if(num==element){
                count++;
            }
        }
        int[] newarr=new int[arr.length-count];
        int index=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=element){
                newarr[index]=arr[i];
                index++;
            }
        }
        return newarr;

    }
    public static int count(int[] arr,int element){
        int i;
        int count=0;
        for(i=0;i<arr.length;i++){
            if(arr[i]==element){
                count++;
            }
        }
        return count;
    }

}
