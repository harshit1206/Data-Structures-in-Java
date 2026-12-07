import java.util.Arrays;

public class CycleSort {
    public static void Swap(int[] arr, int i , int j ){
        int temp = arr[i];
        arr[i]= arr[j];
        arr[j]= temp;
    }
    public static void Cycle(int[] arr){
        int i = 0;
        int end = arr.length-1;
       while(i<end){
           if(i==arr[i]-1){
               i++;
           } else  {
               Swap(arr,i,arr[i]-1);
           }
       }
    }
    public static void main(String[] args) {
        int[] arr = {5 , 3 , 2, 1 , 4};
        Cycle(arr);
        System.out.println(Arrays.toString(arr));
    }
}
