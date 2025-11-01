package Arrays;

public class Array {
    public static void main(String[] args) {
       // int[] myArr=new int[5];
//        myArr[0]=98;
//        myArr[0]=2;
//        myArr[0]=25;
//        myArr[0]=52;
        int[] myArr={98,2,25,52,37};
        int index=0;
        while(index<myArr.length){
            System.out.print(myArr[index]+" ");
            index++;
        }
        System.out.println(" ");
        // updating elemnts
        myArr[1]=5;
        int ind=0;
        while(ind<myArr.length){
            System.out.print(myArr[ind]+" ");
            ind++;
        }
            // Array ordeer of out bound
    }
}
