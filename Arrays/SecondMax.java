package Arrays;

public class SecondMax {
    public static void main(String[] args) {
        int[] arr={82,98,85,92,95};
        int max= Integer.MIN_VALUE;
        int smax=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
       // int smax=max;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>smax && max!=arr[i]){
                smax=arr[i];
            }
        }
        System.out.println("Second largest number is : "+max);
        System.out.println("Second largest number is : "+smax);
    }
}
