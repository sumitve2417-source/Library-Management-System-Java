package advance_batch;


	import java.sql.*;

	public class AddBook implements LibraryInterface{

	    Connection con = DBConnection.getConnection();

	    public void addBook(int id, String title){

	        try{

	            String q = "INSERT INTO books VALUES (?, ?, true)";

	            PreparedStatement ps = con.prepareStatement(q);

	       ps.setInt(1, id);
	        ps.setString(2, title);

	       ps.executeUpdate();

	  System.out.println("Book Added Successfully");

	        } catch (Exception e) {
	            System.out.println(e);
	        }
	    }


	   public void addStudent(int a, String b){}
	  public void issueBook(int a, int b){}
	   public void returnBook(int a, int b){}
	    public void renewBook(int a, int b){}
	  public void showAccount(int a){}
	}


