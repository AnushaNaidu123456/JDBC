import java.sql.*;

public class select {
    public static void main(String[] args) throws SQLException {
        Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/vehicle", "root", "Anu@2005");
        PreparedStatement p = c.prepareStatement("select * from car");
        ResultSet r = p.executeQuery();
        while (r.next()) {
            System.out.println("car details:" + r.getInt("cid") +" "+
                    r.getString("cname") +" " + r.getString("cmodel") +" "
                    + r.getString("ccolor")  +" "+ r.getDouble("cprice")  +" "+
                    r.getInt("noofseats"));
        }
    }
}
