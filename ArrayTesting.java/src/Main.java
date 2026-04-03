import java.util.Random;

public class ArrayTesting {
    public static void main(String[] args) {

        int[] dataPoints = new int[30];

        Random rnd = new Random();

        // Fill array
        for (int i = 0; i < dataPoints.length; i++) {
            dataPoints[i] = rnd.nextInt(50) + 1;
        }

        // Print array
        for (int i = 0; i < dataPoints.length; i++) {
            System.out.print(dataPoints[i]);

            if (i < dataPoints.length - 1) {
                System.out.print(" | ");
            }
        }

        System.out.println();
    }
}

void main() {
}











