package Arrays;

public class ShallowCopy {
    public static void main(String[] args) {
        int[] arr={98,97,86,88,82};
        int[] x=arr;
        x[0]=100;
        System.out.println(arr[0]);
        System.out.println(x[0]);
        // Shallow copy Array modify the values in Original Array
    }
}
