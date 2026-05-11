package advance_batch;

import java.util.Scanner;

public class Mains {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while(true) {

            System.out.println("\n===== LIBRARY SYSTEM =====");

            System.out.println("1. Staff Menu");
            System.out.println("2. Student Menu");
            System.out.println("3. Exit");

            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch(choice) {

            case 1:

                StaffMenu.staffPanel();

                break;

            case 2:

                StudentMenu.studentPanel();

                break;

            case 3:

                System.out.println("Thank You");

                System.exit(0);

            default:

                System.out.println("Invalid Choice");
            }
        }
    }
}
