package Arrays;

public class SegeratingZeroesAndOnes {
    public static void main(String[] args) {
        int[] arr={1,0,0,1,1,0,1,0,0,1,1,1,1,1,0,0,1};
        int numberOfzeroes=0;
        int numberOfOnes=0;
        for(int i=0;i<arr.length;i++){
            if (arr[i] == 0) {
                numberOfzeroes++;
            }
            else{
                numberOfOnes++;
            }
        }
        for(int i=0;i<numberOfzeroes;i++){
            System.out.print(0+" ");
        }
        for(int i=0;i<numberOfOnes;i++){
            System.out.print(1+" ");
        }

    }
}
