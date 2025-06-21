import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Date;

public class DataBase {
    public final String URL = "jdbc:mysql://localhost:3306/lab exam";
    public final String USERNAME = "root";
    public final String PASSWORD = "";

    public DataBase() {}

    // Insert a new plant
    public void insertPlant(String name, String type, String mintemp, String maxtemp, Date dateplanted) {
        try {
            Connection con = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            String sql = "INSERT INTO `add plants` (name, type, mintemp, maxtemp, dateplanted) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement prep = con.prepareStatement(sql);
            prep.setString(1, name);
            prep.setString(2, type);
            prep.setString(3, mintemp);
            prep.setString(4, maxtemp);
            prep.setDate(5, dateplanted);
            int rowsAffected = prep.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Plant inserted successfully!");
            }
            prep.close();
            con.close();
        } catch (Exception e) {
            System.out.println("Database connection failed or insert failed.");
            e.printStackTrace();
        }
    }

    // Update plant info by name
    public void updatePlant(String name, String newType, String newMintemp, String newMaxtemp, Date newDateplanted) {
        try {
            Connection con = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            String sql = "UPDATE `add plants` SET type = ?, mintemp = ?, maxtemp = ?, dateplanted = ? WHERE name = ?";
            PreparedStatement prep = con.prepareStatement(sql);
            prep.setString(1, newType);
            prep.setString(2, newMintemp);
            prep.setString(3, newMaxtemp);
            prep.setDate(4, newDateplanted);
            prep.setString(5, name);
            int rowsAffected = prep.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Plant updated successfully!");
            } else {
                System.out.println("No plant found with the given name.");
            }
            prep.close();
            con.close();
        } catch (Exception e) {
            System.out.println("Update failed.");
            e.printStackTrace();
        }
    }

    // Delete plant by name
    public void deletePlant(String name) {
        try {
            Connection con = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            String sql = "DELETE FROM `add plants` WHERE name = ?";
            PreparedStatement prep = con.prepareStatement(sql);
            prep.setString(1, name);
            int rowsAffected = prep.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Plant deleted successfully!");
            } else {
                System.out.println("No plant found with the given name.");
            }
            prep.close();
            con.close();
        } catch (Exception e) {
            System.out.println("Delete failed.");
            e.printStackTrace();
        }
    }

    // Verify plant by name and type (example usage)
    public boolean verifyPlant(String name, String type) {
        boolean isValid = false;
        try {
            Connection con = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            String sql = "SELECT * FROM `add plants` WHERE name=? AND type=?";
            PreparedStatement preparedStatement = con.prepareStatement(sql);
            preparedStatement.setString(1, name);
            preparedStatement.setString(2, type);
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
