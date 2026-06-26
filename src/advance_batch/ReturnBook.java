package advance_batch;

import java.sql.*;

public class ReturnBook implements LibraryInterface {

    Connection con=DBConnection.getConnection();

    public void returnBook(int studentId, int bookId) {
        try {
      String q1="UPDATE transactions SET return_date=CURDATE() WHERE student_id=? AND book_id=? AND return_date IS NULL";
        PreparedStatement ps = con.prepareStatement(q1);
         ps.setInt(1, studentId);
            ps.setInt(2, bookId);

     int rows=ps.executeUpdate();

      if(rows>0){

          String q2 = "UPDATE Books SET available=true WHERE book_id=?";
           PreparedStatement ps2 = con.prepareStatement(q2);
            ps2.setInt(1, bookId);
           ps2.executeUpdate();
           
           String q3 = "SELECT s.name, b.title " +
                   "FROM students s, books b " +
                   "WHERE s.student_id=? AND b.book_id=?";

       PreparedStatement ps3 = con.prepareStatement(q3);
       ps3.setInt(1, studentId);
       ps3.setInt(2, bookId);

       ResultSet rs = ps3.executeQuery();

       String name = "";
       String title = "";

       if (rs.next()) {
           name = rs.getString("name");
           title = rs.getString("title");
       }

  
     System.out.println("\n----- SLIP -----");
    System.out.println("Student: " + name);
     System.out.println("Book: " + title);
     System.out.println("Return Date: Today");
   System.out.println("Status: RETURNED");
     System.out.println("----------------");

      System.out.println("Book Returned");

            }else{
            System.out.println("No record found");
            }

        }catch(Exception e){
         System.out.println(e);
        }
    }
    public void addStudent(int a, String b) {}

    public void addBook(int a, String b) {}
    public void issueBook(int a, int b) {}
    public void renewBook(int a, int b) {}
    public void showAccount(int a) {}
}
