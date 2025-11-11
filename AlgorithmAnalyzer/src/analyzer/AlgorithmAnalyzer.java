package analyzer;

import java.util.Arrays;
import java.util.Random;

public class AlgorithmAnalyzer {

    public static void main(String[] args) {
        int[] sizes = {100, 500, 1000};
        Random rand = new Random();

        System.out.println("Algorithm: Linear Search");
        System.out.println("Input Size | Time (ms)");
        for (int size : sizes) {
            int[] arr = generateRandomArray(size, rand);
            int target = arr[rand.nextInt(size)];
            long start = System.nanoTime();
            linearSearch(arr, target);
            long end = System.nanoTime();
            double time = (end - start) / 1_000_000.0;
            System.out.printf("%-11d | %.4f\n", size, time);
        }

        System.out.println("\nAlgorithm: Binary Search");
        System.out.println("Input Size | Time (ms)");
        for (int size : sizes) {
            int[] arr = generateRandomArray(size, rand);
            Arrays.sort(arr); // Must sort before binary search
            int target = arr[rand.nextInt(size)];
            long start = System.nanoTime();
            binarySearch(arr, target);
            long end = System.nanoTime();
            double time = (end - start) / 1_000_000.0;
            System.out.printf("%-11d | %.4f\n", size, time);
        }

        System.out.println("\nAlgorithm: Bubble Sort");
        System.out.println("Input Size | Time (ms)");
        for (int size : sizes) {
            int[] arr = generateRandomArray(size, rand);
            long start = System.nanoTime();
            bubbleSort(arr);
            long end = System.nanoTime();
            double time = (end - start) / 1_000_000.0;
            System.out.printf("%-11d | %.4f\n", size, time);
        }

        System.out.println("\nAlgorithm: Quick Sort");
        System.out.println("Input Size | Time (ms)");
        for (int size : sizes) {
            int[] arr = generateRandomArray(size, rand);
            long start = System.nanoTime();
            quickSort(arr, 0, arr.length - 1);
            long end = System.nanoTime();
            double time = (end - start) / 1_000_000.0;
            System.out.printf("%-11d | %.4f\n", size, time);
        }
    }

    // ---------- Helper Methods ----------

    public static int[] generateRandomArray(int size, Random rand) {
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = rand.nextInt(10000);
        }
        return arr;
    }

    public static int linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target)
                return i;
        }
        return -1;
    }

    public static int binarySearch(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (arr[mid] == target)
                return mid;
            else if (arr[mid] < target)
                low = mid + 1;
            else
                high = mid - 1;
        }
        return -1;
    }

    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        boolean swapped;
        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
    }

    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(arr, low, high);
            quickSort(arr, low, pivotIndex - 1);
            quickSort(arr, pivotIndex + 1, high);
        }
    }

    public static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1;
    }
}
