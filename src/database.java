import java.sql.*;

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

    public boolean signUpVerify(String username, String password){
        boolean isValid = false;
        
        try {
            Connection con = DriverManager.getConnection(URL,USERNAME,PASSWORD);
            
            String sql = "SELECT * FROM signup WHERE username=? AND password=?";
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

    public String viewcars(){
        try{
            Connection con = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            String sql = "SELECT * FROM cars";
            PreparedStatement preparedStatement = con.prepareStatement(sql);
            ResultSet resultSet = preparedStatement.executeQuery();
            
            StringBuilder result = new StringBuilder();
            while (resultSet.next()) {
                result.append("Name: ").append(resultSet.getString("name"))
                      .append("\nPlate No: ").append(resultSet.getString("plateno"))
                      .append("\nBrand: ").append(resultSet.getString("brand"))
                      .append("\nModel: ").append(resultSet.getInt("model"))
                      .append("\nEngine No: ").append(resultSet.getInt("engno"))
                      .append("\nColor: ").append(resultSet.getString("color"))
                      .append("\nRate: ").append(resultSet.getInt("rate")).append("\n\n\n");
            }
            
            preparedStatement.close();
            con.close();
            
            return result.toString();
        }catch(Exception e){
            return "No Cars Found";
        }
    }

    public String deleteCars(String plateno) {
        try {
            Connection con = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            
            String sql = "DELETE FROM cars WHERE plateno = ?";
            PreparedStatement preparedStatement = con.prepareStatement(sql);
            preparedStatement.setString(1, plateno);
            
            int rowsAffected = preparedStatement.executeUpdate();
            
            preparedStatement.close();
            con.close();

            if (rowsAffected > 0) {
                return "Car deleted successfully.";
            } else {
                return "No car found with the given name.";
            }
        } catch (Exception e) {
            return "Car deletion failed.";
        }
    }
//idhr sy employee
public String addemp(String name, int ID, int salary, String designation, int phone ) {
    
        try {
            Connection con = DriverManager.getConnection(URL, USERNAME, PASSWORD);
    
            String sql = "INSERT INTO employee (name, ID, salary, designation, phone) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement preparedStatement = con.prepareStatement(sql);
    
            preparedStatement.setString(1, name);
            preparedStatement.setInt(2, ID);
            preparedStatement.setInt(3, salary);
            preparedStatement.setString(4, designation);
            preparedStatement.setInt(5, phone);
            
            int rowsAffected = preparedStatement.executeUpdate();
    
            preparedStatement.close();
            con.close();
            
            return "Employee added successfully";
        } catch (Exception e) {
            return "Employee Insertion failed";
        }
    }
    
    public String viewemp(){
        try{
                    
            Connection con = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            String sql = "SELECT * FROM employee";
            PreparedStatement preparedStatement = con.prepareStatement(sql);
            ResultSet resultSet = preparedStatement.executeQuery();
                            
            StringBuilder result = new StringBuilder();
            while (resultSet.next()) {
            result.append("Name: ").append(resultSet.getString("name"))
            .append("\nID: ").append(resultSet.getInt("ID"))
            .append("\nSalary: ").append(resultSet.getInt("salary"))
            .append("\nDesignation: ").append(resultSet.getString("designation"))
            .append("\nPhone: ").append(resultSet.getInt("Phone")).append("\n\n\n");
         }
                    
            preparedStatement.close();
            con.close();
            
            return result.toString();
        }catch(Exception e){
            return "No Employees Found";
        }
    }

    public String deleteemp(int ID) {
        try {
            Connection con = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            
            String sql = "DELETE FROM employee WHERE ID = ?";
            PreparedStatement preparedStatement = con.prepareStatement(sql);
            preparedStatement.setInt(1, ID);
            
            int rowsAffected = preparedStatement.executeUpdate();
            
            preparedStatement.close();
            con.close();

            if (rowsAffected > 0) {
                return "Employee deleted successfully.";
            } else {
                return "No Employee found with the given ID.";
            }
        } catch (Exception e) {
            return "Employee deletion failed.";
        }
    }
    public boolean customerVerify(String username, String password){
        boolean isValid = false;
        
        try {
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
