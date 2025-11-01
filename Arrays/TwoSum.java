package Arrays;

public class TwoSum {
    public static void main(String[] args) {
        int[] arr={2,5,8,-1,7,0,9,1};
        int target=7;
        int totalPairs=0;
        for(int i=0;i<arr.length;i++){
            for(int j=i;j<arr.length;j++){
                if(arr[i]+arr[j]==target){
                    totalPairs++;
                    System.out.println("Numbers in array are : "+arr[i]+" "+arr[j]);
                }
            }
        }
        System.out.println("Total pairs are : "+totalPairs);
    }
}
