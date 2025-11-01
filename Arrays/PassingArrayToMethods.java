package Arrays;

public class PassingArrayToMethods {
    public static void main(String[] args) {
        int[] arr={22,46,76,55,16};
        System.out.println(arr[2]);
        change(arr);
        System.out.println(arr[2]); //Pass by Reference pe kaam kar raha hai !!
    }
    public static void change(int[] x){
        //Not entire array is passed to Method,just always Method copy the reference
        // or Address of the original or passedArray in Main Method !!
        //Any changes in Array in called Method also reflect in original Array in
        // Main method !!
        //x[2]=88;
        x=new int[]{23,58,47,25,40};
        System.out.println("Reassign "+x[2]);
       //If we reassign new Array in Method,then will create new array does not affect
        // original array in Main Method !!
    }
}