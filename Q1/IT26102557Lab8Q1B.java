import java.util.Scanner;

public class IT26102557Lab8Q1B {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] myArray = new int[5];
        int[] evenArray = new int[5];
        int evenIndex = 0;

        for (int i = 0; i < myArray.length; i++) {
            System.out.print("Enter integer " + (i + 1) + ": ");
            myArray[i] = input.nextInt();
        }

        for (int i = 0; i < myArray.length; i++) {
            if (myArray[i] % 2 == 0) {
                evenArray[evenIndex] = myArray[i];
                evenIndex++;
            }
        }

        System.out.println();
        System.out.println("evenArray Contents:");
        for (int i = 0; i < evenArray.length; i++) {
            System.out.print(evenArray[i] + " ");
        }
    }
}