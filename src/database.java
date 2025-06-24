import java.sql.*;

public class database {
	public final String URL = "jdbc:mysql://localhost:3307/car rental system"; // Your database URL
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


    public String signUp(String username, String password, int phone, String address) {
    
        try {
            Connection con = DriverManager.getConnection(URL, USERNAME, PASSWORD);
    
            String sql = "INSERT INTO signup (Username, Password, Phone, Address) VALUES (?, ?, ?, ?)";
            PreparedStatement preparedStatement = con.prepareStatement(sql);
    
            preparedStatement.setString(1, username);
            preparedStatement.setString(2, password);
            preparedStatement.setInt(3, phone);
            preparedStatement.setString(4, address);
            
            int rowsAffected = preparedStatement.executeUpdate();
    
            preparedStatement.close();
            con.close();

            return "User added successfully";
        } catch (Exception e) {
            return "Insertion failed";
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
public String addcars(String name, String plateno, String brand, int model, int engno, String color, int rate ) {
    
        try {
            Connection con = DriverManager.getConnection(URL, USERNAME, PASSWORD);
    
            String sql = "INSERT INTO cars (name, plateno, brand, model, engno, color, rate ) VALUES (?, ?, ?, ?, ? ,? ,?)";
            PreparedStatement preparedStatement = con.prepareStatement(sql);
    
            preparedStatement.setString(1, name);
            preparedStatement.setString(2, plateno);
            preparedStatement.setString(3, brand);
            preparedStatement.setInt(4, model);
            preparedStatement.setInt(5, engno);
            preparedStatement.setString(6, color);
            preparedStatement.setInt(7, rate);
            
            int rowsAffected = preparedStatement.executeUpdate();
    
            preparedStatement.close();
            con.close();

            return "Car added successfully";
        } catch (Exception e) {
            return "Car Insertion failed";
        }
    }

}
