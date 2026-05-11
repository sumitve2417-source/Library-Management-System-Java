package advance_batch;

import java.sql.*;
import java.time.LocalDate;

public class IssueBook implements LibraryInterface {

	    Connection con = DBConnection.getConnection();

	    public void issueBook(int studentId, int bookId){
	        try{
	      String check="SELECT * FROM books WHERE book_id=? AND available=true";
	          PreparedStatement ps = con.prepareStatement(check);
	            ps.setInt(1, bookId);
	          ResultSet rs = ps.executeQuery();

	            if(rs.next()){

	          String title = rs.getString("title");

	         String insert = "INSERT INTO transactions (student_id, book_id, issue_date, due_date) VALUES (?, ?, CURDATE(), DATE_ADD(CURDATE(), INTERVAL 7 DAY))";
	            PreparedStatement ps2 = con.prepareStatement(insert);
	            ps2.setInt(1, studentId);
	           ps2.setInt(2, bookId);
	              ps2.executeUpdate();

	                String update ="UPDATE books SET available=false WHERE book_id=?";
	           PreparedStatement ps3 = con.prepareStatement(update);
	             ps3.setInt(1, bookId);
	                ps3.executeUpdate();
	                
	                String q2 = "SELECT name FROM students WHERE student_id=?";
	                PreparedStatement ps4 = con.prepareStatement(q2);
	                ps4.setInt(1, studentId);
	              ResultSet rs2 = ps4.executeQuery();

	           String name = "";
	                if (rs2.next()) {
	                    name = rs2.getString("name");
	                }

	               
	             System.out.println("\n----- SLIP -----");
	               System.out.println("Student: " + name);
	             System.out.println("Book: " + title);
	              System.out.println("Issue Date: " + LocalDate.now());
	                System.out.println("Due Date: " + LocalDate.now().plusDays(7));
	              System.out.println("Status: ISSUED");
	               System.out.println("----------------");

	           System.out.println("Book Issued: " +title);

	            }else{
	             System.out.println("Book not available");
	            }
	        } catch(Exception e){
	            System.out.println(e);
	        }
	    }
	    public void addStudent(int a, String b) {}

	    public void addBook(int a, String b) {}
	public void returnBook(int a, int b){}
	    public void renewBook(int a, int b){}
	    public void showAccount(int a){}
}

