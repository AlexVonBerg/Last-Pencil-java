import java.sql.SQLOutput;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();
        String[] parts = input.split(" ");

        int a = Integer.parseInt(parts[0]); // Inclusive A
        int b = Integer.parseInt(parts[1]); // and B
        int n = Integer.parseInt(parts[2]); // Produces N numbers
        int k = Integer.parseInt(parts[3]); // K exclusive


        int globalMaxOfMin = Integer.MAX_VALUE;
        int seedWithMaxOfMin = a;

        for (int i = 0; i <= b - a; i++) {
            Random random = new Random(a + i);

            int maxForThisSeed = Integer.MIN_VALUE;

            for (int j = 0; j < n; j++) {
                int currentNumber = random.nextInt(k);
                maxForThisSeed = Math.max(maxForThisSeed, currentNumber);
            }

            if (maxForThisSeed < globalMaxOfMin) {
                globalMaxOfMin = maxForThisSeed;
                seedWithMaxOfMin = a + i;
            }
        }

        System.out.println(seedWithMaxOfMin);
        System.out.println(globalMaxOfMin);

    }
}
