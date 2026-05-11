
package advance_batch;

import java.util.Scanner;

import advance_batch.Account;

public class Mains {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
       AddStudent as = new AddStudent();
        AddBook ab = new AddBook();
      IssueBook issue = new IssueBook();
     ReturnBook ret = new ReturnBook();
      RenewBook renew = new RenewBook();
    Account acc = new Account();
        ViewTransactions vt = new ViewTransactions();
     System.out.print("Enter Student ID: ");
        int studentId = sc.nextInt();
        
        while (true) {

        System.out.println("\n=================================================");
        System.out.println("         LIBRARY MANAGEMENT SYSTEM");
        System.out.println("=================================================");

        System.out.println(" Student ID : " + studentId);

        System.out.println("-------------------------------------------------");
        System.out.println(" 1. Add Student");
        System.out.println(" 2. Add Book");
        System.out.println(" 3. Issue Book");
        System.out.println(" 4. Return Book");
        System.out.println(" 5. Renew Book");
        System.out.println(" 6. My Account");
        System.out.println(" 7. View Transactions");
        System.out.println(" 8. Exit");
        System.out.println("-------------------------------------------------");

        System.out.print(" Enter Your Choice : ");

        int ch = sc.nextInt();

        switch (ch) {

        case 1:

            System.out.println("\n========== ADD STUDENT ==========");

            System.out.print("Enter Student ID : ");
            int sid = sc.nextInt();

            sc.nextLine();

            System.out.print("Enter Student Name : ");
            String name = sc.nextLine();

            as.addStudent(sid, name);

            break;

        case 2:

            System.out.println("\n========== ADD BOOK ==========");

            System.out.print("Enter Book ID : ");
            int bid = sc.nextInt();

            sc.nextLine();

            System.out.print("Enter Book Title : ");
            String title = sc.nextLine();

            ab.addBook(bid, title);

            break;

        case 3:

            System.out.println("\n========== ISSUE BOOK ==========");

            System.out.print("Enter Book ID : ");

            issue.issueBook(studentId, sc.nextInt());

            break;

        case 4:

            System.out.println("\n========== RETURN BOOK ==========");

            System.out.print("Enter Book ID : ");

            ret.returnBook(studentId, sc.nextInt());

            break;

        case 5:

            System.out.println("\n========== RENEW BOOK ==========");

            System.out.print("Enter Book ID : ");

            renew.renewBook(studentId, sc.nextInt());

            break;

        case 6:

            System.out.println("\n========== ACCOUNT DETAILS ==========");

            acc.showAccount(studentId);

            break;

        case 7:

            System.out.println("\n========== TRANSACTIONS ==========");

            vt.showAll();

            break;

        case 8:

            System.out.println("\n====================================");
            System.out.println("   THANK YOU FOR USING LIBRARY");
            System.out.println("====================================");

            System.exit(0);

        default:

            System.out.println("\n Invalid Choice");
            }
        }
    }
}
