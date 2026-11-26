import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class library_delete
{
    public static void main(String[] args) throws SQLException {
        Connection c= DriverManager.getConnection("jdbc:mysql://localhost:3306/library_db","root","Anu@2005");
        PreparedStatement p=c.prepareStatement("delete from book where id=?");
        p.setInt(1,2);
        p.executeUpdate();
        System.out.println("Deletedd");
    }
}
