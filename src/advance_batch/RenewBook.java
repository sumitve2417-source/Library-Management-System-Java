package advance_batch;

import java.sql.*;

public class RenewBook implements LibraryInterface{

  Connection con=DBConnection.getConnection();

    public void renewBook(int studentId, int bookId){
        try{
     String q = "UPDATE transactions SET due_date = DATE_ADD(due_date, INTERVAL 7 DAY) WHERE student_id=? AND book_id=? AND return_date IS NULL";
       PreparedStatement ps = con.prepareStatement(q);
         ps.setInt(1, studentId);
            ps.setInt(2, bookId);

     int rows=ps.executeUpdate();

   if(rows > 0){
              System.out.println("Book Renewed");
            } else {
              System.out.println("Cannot renew");
            }

        }catch (Exception e){
            System.out.println(e);
    }
    }
    public void addStudent(int a, String b) {}

    public void addBook(int a, String b) {}
  public void issueBook(int a, int b){}
    public void returnBook(int a, int b){}
   public void showAccount(int a){}
}
