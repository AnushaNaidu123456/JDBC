import java.sql.*;

public class ABC {
    public static void main(String[] args)throws Exception {
        String url="jdbc:mysql://localhost:3306/anusha";
        String username="root";
        String password="Anu@2005";
        String sql="alter table java add branch varchar(50)";
        Connection c= DriverManager.getConnection(url,username,password);
        PreparedStatement p=c.prepareStatement(sql);
        p.setInt(1,5);
        int n=p.executeUpdate();
        System.out.println(n+ " updated succesfully");
    }
}
