import java.util.Arrays;


public class Main {
    public static void main(String[] args) {
        // Start measuring execution time
        long startTime = System.nanoTime();

        count_function(10000000);

        int[] RandomArrayGenerator = new int[1000000];
        Arrays.sort(RandomArrayGenerator);
        
        // Stop measuring execution time
        long endTime = System.nanoTime();

        // Calculate the execution time in milliseconds
        long executionTime = (endTime - startTime) / 1000000;

        System.out.println("Counting to 10000000 takes " + executionTime + "ms");
    }

    private static void count_function(int i) {
    }
    public static void insertionSort(int[] array) {
        for (int i = 1; i < array.length; i++) {
            int key = array[i];
            int j = i - 1;

            // Move elements greater than key one position ahead
            while (j >= 0 && array[j] > key) {
                array[j + 1] = array[j];
                j--;
            }

            array[j + 1] = key;
        }
        //Array Size	Time (ms)
        //10000	0
        //100000	3
        //100000	4
        //100000	2
        //100000	3
        //1000000	10
        //1000000	9
        //1000000	7
        //1000000	10
        //10000000	30
        //10000000	30
        //10000000	27
        //10000000	28
    }
    public static void selectionSort(int[] array) {
        int n = array.length;

        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;

            // Find the index of the smallest element in the unsorted part
            for (int j = i + 1; j < n; j++) {
                if (array[j] < array[minIndex]) {
                    minIndex = j;
                }
            }

            // Swap the found minimum element with the first unsorted element
            int temp = array[minIndex];
            array[minIndex] = array[i];
            array[i] = temp;
        }
        //1000	    4
        //1000	    4
        //1000	    3
        //1000	    3
        //10000	    24
        //10000	    23
        //10000	    22
        //10000	    30
        //100000	1427
        //100000	1520
        //100000	1465
        //100000	1460
    }
    public static void heapSort(int[] array) {
        int n = array.length;

        // Build max heap
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(array, n, i);
        }

        // Extract elements from heap one by one
        for (int i = n - 1; i > 0; i--) {
            // Move current root to end
            int temp = array[0];
            array[0] = array[i];
            array[i] = temp;

            // Call max heapify on the reduced heap
            heapify(array, i, 0);
        }
        //10000	    1
        //10000	    0
        //10000	    0
        //10000	    1
        //100000	3
        //100000	3
        //100000	3
        //100000	4
        //1000000	14
        //1000000	10
        //1000000	14
        //1000000	13
    }

    // 🧱 Heapify a subtree rooted at index i
    public static void heapify(int[] array, int heapSize, int i) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < heapSize && array[left] > array[largest]) {
            largest = left;
        }

        if (right < heapSize && array[right] > array[largest]) {
            largest = right;
        }

        if (largest != i) {
            int swap = array[i];
            array[i] = array[largest];
            array[largest] = swap;

            // Recursively heapify the affected subtree
            heapify(array, heapSize, largest);
        }
    }
    //Java.sort Results
    //10000	    0
    //10000	    0
    //10000	    0
    //10000	    0
    //100000	2
    //100000	1
    //100000	2
    //100000	2
    //1000000	8
    //1000000	7
    //1000000	8
    //1000000	6


}