
public class Main {
    public static void main(String[] args) {
        // Start measuring execution time
        long startTime = System.nanoTime();

        count_function(10000000);

        // Stop measuring execution time
        long endTime = System.nanoTime();

        // Calculate the execution time in milliseconds
        long executionTime = (endTime - startTime) / 1000000;

        System.out.println("Counting to 10000000 takes " + executionTime + "ms");
    }

    private static void count_function(int i) {
    }
}