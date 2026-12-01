import java.util.Scanner;

public class IT26102557Lab8Q3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] numbers = new int[5];

        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter positive integer " + (i + 1) + ": ");
            int temp = input.nextInt();

            if (temp > 0) {
                numbers[i] = temp;
            } else {
                System.out.println("Invalid input! Please enter a positive number greater than 0.");
                i--;
            }
        }

        int max = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }

        System.out.println();
        System.out.println("Array Contents:");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }

        System.out.println();
        System.out.println("Largest Number: " + max);
    }
}