package Arrays;

public class ForEachLoop {
    public static void main(String[] args) {
        int[] arr={92,98,97,95,91};
//        int
//        for(int ele : arr){  // for int element in array
//            // Array ki copy ban rahi hai !!
//            System.out.println(ele+" ");
//        }
        for(int ele : arr){
            ele*=2;
        }
        for(int ele : arr){
            System.out.print(ele+" ");
        }
    }
}
