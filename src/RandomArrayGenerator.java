import java.util.Random;

public class RandomArrayGenerator {
    public static void main(String[] args) {
        int size = 1000000; // Size of the array
        int[] randomArray = new int[size];

        Random rand = new Random();

        for (int i = 0; i < size; i++) {
            randomArray[i] = rand.nextInt(1000000); // Generates integers from 0 to 999
        }
        
        Main.insertionSort(randomArray);
        Main.selectionSort(randomArray);
        Main.heapSort(randomArray);
        // Optional: Print first 10 elements to verify
        for (int i = 0; i < 10; i++) {
            System.out.println("Element " + i + ": " + randomArray[i]);
        }
    }

}
