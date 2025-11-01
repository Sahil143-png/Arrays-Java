package Arrays;

public class WaveArray {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5};
        waveArray(arr);
    }
    public static void waveArray(int[] arr){
        for(int i=0;i<arr.length-1;i+=2){
            // if(i==arr.length) break;
            int temp=arr[i];
            arr[i]=arr[i+1];
            arr[i+1]=temp;
        }
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
