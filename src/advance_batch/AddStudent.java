package advance_batch;


import java.sql.*;

public class AddStudent implements LibraryInterface{

 Connection con = DBConnection.getConnection();

    public void addStudent(int id, String name){

        try{

       String q = "INSERT INTO students VALUES (?, ?)";

        PreparedStatement ps= con.prepareStatement(q);

         ps.setInt(1, id);
            ps.setString(2, name);

         ps.executeUpdate();

            System.out.println("Student Added Successfully");

        } catch(Exception e) {
           System.out.println(e);
        }
    }

  
  public void addBook(int a, String b){}
   public void issueBook(int a, int b){}
  public void returnBook(int a, int b){}
  public void renewBook(int a, int b){}
    public void showAccount(int a) {}
}
