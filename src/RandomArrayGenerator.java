import java.util.Random;

public class RandomArrayGenerator {
    public static void main(String[] args) {
        int size = 10000; // Size of the array
        int[] randomArray = new int[size];

        Random rand = new Random();

        for (int i = 0; i < size; i++) {
            randomArray[i] = rand.nextInt(10000); // Generates integers from 0 to 999
        }

        // Optional: Print first 10 elements to verify
        for (int i = 0; i < 10; i++) {
            System.out.println("Element " + i + ": " + randomArray[i]);
        }
    }

}
