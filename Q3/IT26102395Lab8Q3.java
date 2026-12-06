
import java.util.Scanner;

public class IT26102395Lab8Q3 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[] numbers = new int[6];

        int i = 0;

        while (i < 6) {

            System.out.print("Enter Positive Number: ");
            int num = input.nextInt();

            if (num <= 0) {
                System.out.println("Please Enter Positive Number");
            }
            else {
                numbers[i] = num;
                i++;
            }
        }

        int max = numbers[0];

        for (int j = 0; j < 6; j++) {

            if (numbers[j] > max) {
                max = numbers[j];
            }
        }

        System.out.println("Array Contents:");

        for (int j = 0; j < 6; j++) {
            System.out.print(numbers[j] + " ");
        }

        System.out.println();
        System.out.println("Maximum Number: " + max);
    }
}
