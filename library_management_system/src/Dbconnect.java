import java.sql.*;

public class Dbconnect {


//    Connection con = DriverManager.getConnection(url, user, password);
//    Statement stmt = con.createStatement("Select password from testdb");
//    ResultSet rs = stmt.executeQuery(String.valueOf(stmt));

    public Dbconnect(){
        String url = "jdbc:mysql://localhost:3306/testdb"; // JDBC URL
        String user = "root";
        String password = "Root@123";
        String query = "Select password from users";
        try {
            Connection con = DriverManager.getConnection(url, user, password);
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            while (rs.next()) {
                String pwd = rs.getString("password");
                System.out.println("Password: " + pwd);
            }
            con.close();
        }
        catch(SQLException e) {
            e.printStackTrace();
        }
    }
    public static void main(String[] args){
        new Dbconnect();
    }
}
