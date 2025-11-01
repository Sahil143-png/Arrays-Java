package Arrays;

public class Question1 {
    public static void main(String[] args) {
        int[] arr={91,98,97,94,92,95};
        int sum=0;
        int Multi=1;
        for(int i=0;i<arr.length;i++){
            if(i%2==0){
                sum=sum+arr[i];
            }
            else{
                Multi=arr[i]*2*Multi;
            }
        }
        System.out.println("Ans1 "+sum);
        System.out.println("Ans2 "+Multi);
    }
}
