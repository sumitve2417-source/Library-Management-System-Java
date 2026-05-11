package advance_batch;

import java.sql.*;

public class ViewTransactions{

    Connection con=DBConnection.getConnection();

    public void showAll(){
        try{
            String q="SELECT t.trans_id, s.name, b.title, t.issue_date, t.due_date, t.return_date " +
                       "FROM transactions t " +
                       "JOIN students s ON t.student_id = s.student_id " +
                       "JOIN books b ON t.book_id = b.book_id";

   PreparedStatement ps = con.prepareStatement(q);
            ResultSet rs = ps.executeQuery();

       System.out.println("ID| Name  |     Book    |     Issue  |     Due    | Return");

            while (rs.next()) {
                System.out.println(
               rs.getInt("trans_id") + " | " +
                rs.getString("name") + " | " +
                rs.getString("title") + " | " +
               rs.getDate("issue_date") + " | " +
              rs.getDate("due_date") + " | " +
                rs.getDate("return_date")
       );
        }

        }catch (Exception e){
            System.out.println(e);
        }
}
}

