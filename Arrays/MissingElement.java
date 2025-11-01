package Arrays;

public class MissingElement {
    public static void main(String[] args) {
        int[] arr={1,11,3,4,5,6,7,9,10,2};
        int n=arr.length+1;
        int arrsum=n*(n+1)/2;
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
        }
        int Missing=arrsum-sum;
        System.out.println("Missing element in array is "+Missing);
    }
}
