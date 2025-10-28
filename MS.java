import java.util.Arrays;
import java.util.Scanner;
public class MS {
    private static void mergesort(int[] arr) {
        if (arr.length < 2) {
            return; // Array is already sorted
        }
        
        int mid = arr.length / 2;
        int[] left = new int[mid];
        int[] right = new int[arr.length - mid];
        
        // Fill the left and right arrays
        for (int i = 0; i < mid; i++) {
            left[i] = arr[i];
        }
        for (int i = mid; i < arr.length; i++) {
            right[i - mid] = arr[i];
        }
        
        // Recursively sort both halves
        mergesort(left);
        mergesort(right);
        
        // Merge the sorted halves
        merge(arr, left, right);
    }
    private static void merge(int[] arr, int[] left, int[] right) {
        int i = 0, j = 0, k = 0;
        
        // Merge the two arrays
        while (i < left.length && j < right.length) {
            if (left[i] <= right[j]) {
                arr[k++] = left[i++];
            } else {
                arr[k++] = right[j++];
            }
        }
        
        // Copy remaining elements of left array, if any
        while (i < left.length) {
            arr[k++] = left[i++];
        }
        
        // Copy remaining elements of right array, if any
        while (j < right.length) {
            arr[k++] = right[j++];
        }
    }
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the number of elements in the array:");
        int n = s.nextInt();
        int [] arr = new int[n];
        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < n; i++) {
            arr[i] = s.nextInt();
        }
        System.out.println("Original array:");
        System.out.println(Arrays.toString(arr));
        
        mergesort(arr);
        
        System.out.println("Sorted array:");
        System.out.println(Arrays.toString(arr));
        s.close();
    }
}
