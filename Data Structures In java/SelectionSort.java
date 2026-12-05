import java.util.Arrays;

public class SelectionSort {
    public static void swap(int[] arr,int i , int j ) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    static void selection(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            int last = arr.length - 1 - i;
            int max = 0;

            for (int j = 0; j <= last; j++) {
                if (arr[j] > arr[max]) {
                    max = j;
                }
            }

            swap(arr, max, last);
        }
    }
    public static void main(String[] args) {
        int[] arr = {5, 3 , 6 , 2, 1 };
        selection(arr);
        System.out.println(Arrays.toString(arr));
    }

}
