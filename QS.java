// import java.util.Arrays;
// import java.util.Scanner;

// public class QS {

//     public static void quickSort(int[] arr, int low, int high) {
//         if (low < high) {
//             int pivot = partition(arr, low, high);  // Get pivot index
//             quickSort(arr, low, pivot - 1);         // Sort left part
//             quickSort(arr, pivot + 1, high);        // Sort right part
//         }
//     }

//     private static int partition(int[] arr, int low, int high) {
//         int pivot = arr[high]; // Choosing last element as pivot
//         int i = low - 1;       // Index of smaller element

//         for (int j = low; j < high; j++) {
//             if (arr[j] <= pivot) {
//                 i++;
//                 // Swap arr[i] and arr[j]
//                 int temp = arr[i];
//                 arr[i] = arr[j];
//                 arr[j] = temp;
//             }
//         }

//         // Swap pivot into correct position
//         int temp = arr[i + 1];
//         arr[i + 1] = arr[high];
//         arr[high] = temp;

//         return i + 1; // Return the pivot index
//     }

//     public static void main(String[] args) {
//         Scanner s = new Scanner(System.in);
//         System.out.println("Enter the number of elements in the array:");
//         int n = s.nextInt();
//         int[] arr = new int[n];

//         System.out.println("Enter the elements of the array:");
//         for (int i = 0; i < n; i++) {
//             arr[i] = s.nextInt();
//         }

//         System.out.println("Original array:");
//         System.out.println(Arrays.toString(arr));

//         quickSort(arr, 0, arr.length - 1);

//         System.out.println("Sorted array:");
//         System.out.println(Arrays.toString(arr));
//         s.close();
//     }
// }


import java.util.*;

public class QS {
    static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int p = partition(arr, low, high);
            quickSort(arr, low, p - 1);
            quickSort(arr, p + 1, high);
        }
    }

    static int partition(int[] arr, int low, int high) {
        int pivot = arr[high], i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) swap(arr, ++i, j);
        }
        swap(arr, i + 1, high);
        return i + 1;
    }

    static void swap(int[] arr, int i, int j) {
        int temp = arr[i]; arr[i] = arr[j]; arr[j] = temp;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements in the array:");
        int n = sc.nextInt(), arr[] = new int[n];
        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();
        quickSort(arr, 0, n - 1);
        System.out.println(Arrays.toString(arr));
        sc.close();
    }
}
