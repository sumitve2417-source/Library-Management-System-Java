package advance_batch;

import java.sql.*;
import java.util.Scanner;

public class StaffMenu {

    public static void staffPanel() {
     Scanner sc = new Scanner(System.in);

        Connection con = DBConnection.getConnection();

     AddStudent as = new AddStudent();
        AddBook ab = new AddBook();

     ViewTransactions vt = new ViewTransactions();

        try{

            System.out.print("\nEnter Staff ID: ");

            int staffId = sc.nextInt();

        String q = "SELECT * FROM staff WHERE staff_id=?";

            PreparedStatement ps = con.prepareStatement(q);

            ps.setInt(1, staffId);

            ResultSet rs = ps.executeQuery();

        if(rs.next()){

                String name=rs.getString("name");

                System.out.println("\nWelcome " + name);

                while(true){

               System.out.println("\n========== STAFF MENU ==========");

                 System.out.println("1. Add Student");
                    System.out.println("2. Add Book");
                 System.out.println("3. View Transactions");
                System.out.println("4. Back");

                    System.out.print("Enter Choice: ");

                    int ch = sc.nextInt();

                    switch (ch) {

                    case 1:

                   System.out.print("Enter Student ID: ");
                        int sid = sc.nextInt();

                        sc.nextLine();

                        System.out.print("Enter Student Name: ");
                        String sname = sc.nextLine();

                        as.addStudent(sid, sname);

                        break;

                    case 2:

                      System.out.print("Enter Book ID: ");
                        int bid = sc.nextInt();

                     sc.nextLine();

                        System.out.print("Enter Book Title: ");
                        String title = sc.nextLine();

                        ab.addBook(bid, title);

                        break;

                    case 3:

                        vt.showAll();

                        break;

                    case 4:

                        return;

                    default:

                  System.out.println("Invalid Choice");
                    }
                }

            } else {

                System.out.println("Invalid Staff ID");
            }

        } catch (Exception e) {

            System.out.println(e);
        }
    }
}