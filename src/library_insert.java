import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class library_insert {
    public static void main(String[] args) throws SQLException {
        Connection c= DriverManager.getConnection("jdbc:mysql://localhost:3306/library_db","root","Anu@2005");
        PreparedStatement p=c.prepareStatement("insert into book values(?,?,?,?)");
        p.setInt(1,5);
        p.setString(2,"The Monk Who Sold His Ferrari");
        p.setString(3,"Robin Sharma");
        p.setDouble(4,225);
        p.executeUpdate();
        System.out.println("inserted");
    }
}
