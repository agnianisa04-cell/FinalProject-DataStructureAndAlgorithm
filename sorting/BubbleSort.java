package sorting;

/**
 * Utilitas algoritma pengurutan Bubble Sort.
 */
public class BubbleSort {

    /**
     * Mengurutkan array integer secara ascending menggunakan Bubble Sort.
     * Time Complexity: Best O(n), Average/Worst O(n^2).
     *
     * @param arr Array integer yang akan diurutkan.
     */
    public static void sort(int[] arr) {
        int n = arr.length;
        boolean swapped;

        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) break; // Optimasi jika array sudah terurut
        }
    }
}