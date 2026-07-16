import java.sql.*;
public class App {
    public static void main(String[] args) throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        
        String url = "jdbc:mysql://localhost:3306/student_db";
        String user = "root";
        String password = "#Arpan@2005";
        Connection connect = DriverManager.getConnection(url,user,password);
        Statement statement = connect.createStatement();

        // execute query
        String sql = "INSERT INTO studentinfo(id, sname, sage, scity) VALUES (1,'Rohan',17,'Bengaluru')";
        int rowAffected = statement.executeUpdate(sql);


        if(rowAffected==0){
            System.out.println("Unable to insert the data");

        }
        else{
            System.out.println("Data Inserted Successfully!");

        }
        
        statement.close();
        connect.close();
    }
}
