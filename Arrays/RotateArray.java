package Arrays;
import java.util.Arrays;
public class RotateArray {

    static void rotateArr(int arr[],int d){
        int n=arr.length;
        d=d%n;
        reverse(arr,0,d-1);
        reverse(arr,d,n-1);
        reverse(arr,0,n-1);
    }
    static void reverse(int arr[],int i,int j){
        while(i<j){
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;
        }
    }
    public static void main(String[] args) {
        int[] arr={94,95,85,91,92,98,97};
        int d=5;
        rotateArr(arr,d);
//        System.out.println(Arrays.toString(arr));
//        for(int ele:arr){
//            System.out.print(arr+" ");
//        }
        System.out.print("Rotated array: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
