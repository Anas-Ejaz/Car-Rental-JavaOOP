import java.sql.*;
import java.util.ArrayList;
public class database {
	public final String URL = "jdbc:mysql://localhost:3306/car rental system"; // Your database URL
    public final String USERNAME = "root";  // Your database username
    public final String PASSWORD = "";  // Your database password
    
    public boolean verifyUser(String username, String password){
        boolean isValid = false;
        
        try {
            // connection succeeded
            Connection con = DriverManager.getConnection(URL,USERNAME,PASSWORD);
            
            String sql = "SELECT * FROM login WHERE username=? AND password=?";
            PreparedStatement preparedStatement = con.prepareStatement(sql);
            preparedStatement.setString(1, username);
            preparedStatement.setString(2, password);

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                isValid = true;
            }

            preparedStatement.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Database connection failed");
        }

        return isValid;
    }


    public void insertUser(String username, String password) {
    
        try {
            Connection con = DriverManager.getConnection(URL, USERNAME, PASSWORD);
    
            String sql = "INSERT INTO login (username, password) VALUES (?, ?)";
            PreparedStatement preparedStatement = con.prepareStatement(sql);
    
            preparedStatement.setString(1, username);
            preparedStatement.setString(2, password);
    
            int rowsAffected = preparedStatement.executeUpdate();
    
            if (rowsAffected > 0) {
                System.out.println("User inserted successfully!");
            }
    
            preparedStatement.close();
            con.close();
        } catch (Exception e) {
            System.out.println("Database connection failed or insert failed.");
            e.printStackTrace();    
        }
    }
    
}
