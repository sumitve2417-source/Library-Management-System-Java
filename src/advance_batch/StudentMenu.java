package advance_batch;

import java.util.Scanner;

public class StudentMenu {

    public static void studentPanel() {

     Scanner sc = new Scanner(System.in);

      IssueBook issue = new IssueBook();

        ReturnBook ret = new ReturnBook();

    RenewBook renew = new RenewBook();

        Account acc = new Account();

        System.out.print("\nEnter Student ID: ");

        int studentId = sc.nextInt();

        while(true){

            System.out.println("\n========== STUDENT MENU ==========");

            System.out.println("Student ID: " + studentId);

         System.out.println("1. Issue Book");
            System.out.println("2. Return Book");
           System.out.println("3. Renew Book");
            System.out.println("4. My Account");
            System.out.println("5. Back");

            System.out.print("Enter Choice: ");

            int ch = sc.nextInt();

            switch (ch) {

            case 1:

                System.out.print("Enter Book ID: ");

                issue.issueBook(studentId, sc.nextInt());

                break;

            case 2:

                System.out.print("Enter Book ID: ");

                ret.returnBook(studentId, sc.nextInt());

                break;

            case 3:

                System.out.print("Enter Book ID: ");

                renew.renewBook(studentId, sc.nextInt());

                break;

            case 4:

                acc.showAccount(studentId);

                break;

            case 5:

                return;

            default:

                System.out.println("Invalid Choice");
            }
        }
    }
}