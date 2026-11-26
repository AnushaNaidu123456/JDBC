import java.sql.*;

public class library_fetch {
    public static void main(String[] args) throws SQLException {
        Connection c= DriverManager.getConnection("jdbc:mysql://localhost:3306/library_db","root","Anu@2005");
        PreparedStatement p=c.prepareStatement("select * from book");
        ResultSet r=p.executeQuery();
        while(r.next()) {
            System.out.println(r.getInt("id") + " " + r.getString("name") +
                    " " + r.getString("author") + " " + r.getDouble("price"));
        }
    }
}
