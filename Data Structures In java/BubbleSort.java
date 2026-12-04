import java.util.Arrays;

public class BubbleSort {
    public static void swap(int[] arr,int i , int j ){
        int temp = arr[i];
        arr[i]= arr[j];
        arr[j]=temp;
    }
    static void bubble(int[] arr){

        for(int i = 0;i<arr.length;i++){
            boolean swapped = false;
            for(int j = 1;j<arr.length-i;j++){
                if(arr[j]<arr[j-1]){
                    swap(arr,j,j-1);
                    swapped = true;
                }
            }
            if(swapped = false){
                break;
            }
        }
    }
    public static void main(String[] args) {
        int[] arr = {5, 3 , 6 , 2, 1 };
        bubble(arr);
        System.out.println(Arrays.toString(arr));
    }

}
