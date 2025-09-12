
public class Main {
    public static void main(String[] args) {
        // Start measuring execution time
        long startTime = System.nanoTime();

        count_function(10000000);

        int[] RandomArrayGenerator = new int[10000];
        insertionSort(RandomArrayGenerator);
        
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
    }
}