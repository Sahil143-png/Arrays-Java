package Arrays;

public class RervesingPartOfArray {
    public static void main(String[] args) {
        int[] arr={6,8,1,2,4,9,8,8};
        int n=arr.length;
//        for(int i=0;i<n/2;i++){
//            int temp=arr[i];
//            arr[i]=arr[n-i-1];
//            arr[n-i-1]=temp;
//        }
//        System.out.println();
//    for(int ele :arr) System.out.print(ele+" ");
        int i=2;int j=5;
        n=arr.length-1;
        while(i<j){
            //swap
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;
        }
//        for(int k=0;k<n;k++){
//            System.out.print(arr[k]+" ");
//        }
        System.out.println("Reversed array is ");
        for(int ele : arr){
            System.out.print(ele+" ");
        }

    }
}
