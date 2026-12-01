import java.util.Scanner;

public class IT26102557Lab8Q4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] studentIDs = new int[8];

        for (int i = 0; i < studentIDs.length; i++) {
            System.out.print("Enter Student ID " + (i + 1) + ": ");
            int id = input.nextInt();

            if (id > 0) {
                studentIDs[i] = id;
            } else {
                System.out.println("Invalid Student ID! ID must be positive.");
                i--;
            }
        }

        System.out.println();
        System.out.print("Enter Student ID to search: ");
        int searchID = input.nextInt();

        boolean found = false;
        for (int i = 0; i < studentIDs.length; i++) {
            if (studentIDs[i] == searchID) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("Student ID " + searchID + " exists in the array.");
        } else {
            System.out.println("Student ID " + searchID + " does NOT exist in the array.");
        }
    }
}