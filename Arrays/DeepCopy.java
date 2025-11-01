package Arrays;
import java.util.Arrays;
public class DeepCopy {
    public static void main(String[] args) {
        int[] arr={98,92,94,95,91};
        int[] x=Arrays.copyOf(arr,arr.length);
      //  System.out.println(arr[0]);
        x[0]=88;
        System.out.println(arr[0]);
        System.out.println(x[0]);
        // Deep copy creates a copy of original array which is a fresh array
        // and changes in new array does not effect original array !!
    }
}
