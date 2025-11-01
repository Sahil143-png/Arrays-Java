package Arrays;
import java.util.Arrays;
public class ArraysSort {
    public static void main(String[] args) {
        int[] arr={88,89,67,95,92};
        print(arr);
        Arrays.sort(arr);
        print(arr);
    }

    public static void print(int[] arr){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
}
