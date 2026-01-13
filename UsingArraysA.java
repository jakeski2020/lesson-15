//worked with chloe for a-c

import java.util.Arrays;
import java.util.Scanner;
public class UsingArraysA {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] values = new int[10];
        int currentSize = 0;
        System.out.println("Enter up to 10 integer values (type 'q' to quit):");
        while (currentSize < values.length) {
            String input = scanner.next();
            if (input.equalsIgnoreCase("q")) {
                break;
            }
            int number = Integer.parseInt(input);
            values[currentSize] = number;
            currentSize++;
        }
        System.out.print("*");
        for (int i = 0; i < currentSize; i++) {
            System.out.print(values[i] + "*");
        }
        System.out.println();
        Arrays.sort(values, 0, currentSize);
        for (int i = currentSize - 1; i >= 0; i--) {
            System.out.print(values[i]);
            if (i > 0) {
                System.out.print(",");
            }
        }
        System.out.println();
    }
}
