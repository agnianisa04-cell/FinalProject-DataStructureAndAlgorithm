package demo;

import sorting.BubbleSort;
import java.util.Arrays;

public class DemoSort {
    public static void main(String[] args) {
        int[] data = {64, 34, 25, 12, 22, 11, 90};

        System.out.println("=== Testing BubbleSort ===");
        System.out.println("Sebelum diurutkan: " + Arrays.toString(data));

        BubbleSort.sort(data);

        System.out.println("Setelah diurutkan: " + Arrays.toString(data));
    }
}