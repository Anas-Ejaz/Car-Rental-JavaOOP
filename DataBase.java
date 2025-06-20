import java.sql.*;

public class DataBase {
	public final String URL = "jdbc:mysql://localhost:3306/exam"; // Your database URL
    public final String USERNAME = "root";  // Your database username
    public final String PASSWORD = "";  // Your database password
    

    public void insert(String username, String password, int phone, String address) {// Insert jo jo k
    
        try {
            Connection con = DriverManager.getConnection(URL, USERNAME, PASSWORD);
    
            String sql = "INSERT INTO customer (Username, Password, Phone, Address) VALUES (?, ?, ?, ?)";
            PreparedStatement preparedStatement = con.prepareStatement(sql);
    
            preparedStatement.setString(1, username);
            preparedStatement.setString(2, password);
            preparedStatement.setInt(3, phone);
            preparedStatement.setString(4, address);
            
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

    public boolean verifyCustomer(String username, String password){
        boolean isValid = false;
        
        try {
            // connection succeeded
            Connection con = DriverManager.getConnection(URL,USERNAME,PASSWORD);
            
            String sql = "SELECT * FROM customer WHERE username=? AND password=?";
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

}
