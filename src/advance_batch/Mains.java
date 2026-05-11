
package advance_batch;

import java.util.Scanner;

import advance_batch.Account;

public class Mains {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

      IssueBook issue = new IssueBook();
     ReturnBook ret = new ReturnBook();
      RenewBook renew = new RenewBook();
    Account acc = new Account();
        ViewTransactions vt = new ViewTransactions();
     System.out.print("Enter Student ID: ");
        int studentId = sc.nextInt();

        while(true){

         System.out.println("\n1. Issue");
       System.out.println("2. Return");
         System.out.println("3. Renew");
        System.out.println("4. Account");
         System.out.println("5. Transactions"); 
            System.out.println("6. Exit");
            
            int ch =sc.nextInt();

            switch (ch){
             case 1:
                 System.out.print("Book ID: ");
                  issue.issueBook(studentId, sc.nextInt());
                    break;

         case 2:
               System.out.print("Book ID: ");
                  ret.returnBook(studentId, sc.nextInt());
                    break;

            case 3:
                System.out.print("Book ID: ");
                  renew.renewBook(studentId, sc.nextInt());
                    break;

          case 4:
              acc.showAccount(studentId);
                    break;

          case 5:
                 vt.showAll();
                    break;
                    
                case 6:
                    return;

               default:
                    System.out.println("Invalid");
            }
        }
    }
}
