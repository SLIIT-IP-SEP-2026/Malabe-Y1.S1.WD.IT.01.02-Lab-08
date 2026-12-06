
import java.util.Scanner;

public class IT26102395Lab8Q4 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[] studentsArray = new int[8];

        int i = 0;

        while (i < 8) {

            System.out.print("Enter Student ID for Student " + (i + 1) + ": ");
            int id = input.nextInt();

            if (id <= 0) {
                System.out.println("Error: Please Enter ONLY Positive Numbers");
            } else {
                studentsArray[i] = id;
                i++;
            }
        }

        System.out.print("Enter a Student ID to Search: ");
        int searchID = input.nextInt();

        boolean found = false;

        for (int j = 0; j < 8; j++) {

            if (studentsArray[j] == searchID) {
                found = true;
            }
        }

        if (found) {
            System.out.println("Student is Available");
        } else {
            System.out.println("Student is Not Available");
        }
    }
}
