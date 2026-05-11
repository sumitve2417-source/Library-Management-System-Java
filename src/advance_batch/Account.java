package advance_batch;

import java.sql.*;

public class Account implements LibraryInterface{

  Connection con=DBConnection.getConnection();

  public void showAccount(int studentId){
        try{
            String q = "SELECT book_id, due_date FROM transactions WHERE student_id=? AND return_date IS NULL";
     PreparedStatement ps = con.prepareStatement(q);
         ps.setInt(1, studentId);

       ResultSet rs = ps.executeQuery();

      System.out.println("Book ID | Due Date");

            while(rs.next()){
                System.out.println(rs.getInt("book_id") + "     | " + rs.getDate("due_date"));
    }

    } catch(Exception e){
            System.out.println(e);
  }
    }
  public void addStudent(int a, String b) {}

  public void addBook(int a, String b) {}
  public void issueBook(int a, int b){}
   public void returnBook(int a, int b){}
    public void renewBook(int a, int b){}
}

