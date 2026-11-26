import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class insert {
    public static void main(String[] args) throws SQLException {
        String url1="jdbc:mysql://localhost:3306/vehicle";
        String username="root";
        String password="Anu@2005";
        String sql="insert into car values(?,?,?,?,?,?)";
        Connection c= DriverManager.getConnection(url1,username,password);
        PreparedStatement p=c.prepareStatement(sql);
        p.setInt(1,5);
        p.setString(2,"lambarginii");
        p.setString(3,"jk4ghj4");
        p.setString(4,"black");
        p.setInt(5,95900000);
        p.setInt(6,4);

        int n=p.executeUpdate();
        System.out.println(n+ " inserted");

    }
}
