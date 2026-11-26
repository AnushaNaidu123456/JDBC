import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class delete {
    public static void main(String[] args)throws Exception {
        Connection c= DriverManager.getConnection("jdbc:mysql://localhost:3306/vehicle","root","Anu@2005");
        PreparedStatement p=c.prepareStatement("delete from car where cname=?");
        p.setString(1,"Fortuner");
        p.executeUpdate();
        System.out.println("Deleteddd");
    }
}
