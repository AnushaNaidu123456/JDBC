import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class update {
    public static void main(String[] args) throws SQLException {
        Connection c= DriverManager.getConnection("jdbc:mysql://localhost:3306/vehicle","root","Anu@2005");
        PreparedStatement p=c.prepareStatement("update car set cname=? where cid=?");
        p.setString(1,"legender");
        p.setInt(2,3);
        p.executeUpdate();
        System.out.println("updated!!");
    }
}
