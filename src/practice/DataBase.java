// package practice;
// import java.sql.*;

// public class DataBase {
// 	public final String URL = "jdbc:mysql://localhost:3306/lab exam"; // Your database URL
//     public final String USERNAME = "root";  // Your database username
//     public final String PASSWORD = "";  // Your database password
    


//     // Insert into Database
//     public void insert(String username, String password, int phone, String address) {// Insert jo jo k
    
//         try {
//             Connection con = DriverManager.getConnection(URL, USERNAME, PASSWORD);
    
//             String sql = "INSERT INTO ZaraAnns (Username, Password, Phone, Address) VALUES (?, ?, ?, ?)";
//             PreparedStatement prep = con.preparedStatement(sql);
    
//             prep.setString(1, username);
//             prep.setString(2, password);
//             prep.setInt(3, phone);
//             prep.setString(4, address);
            
//             int rowsAffected = prep.executeUpdate();
    
//             if (rowsAffected > 0) {
//                 System.out.println("User inserted successfully!");
//             }
    
//             prep.close();
//             con.close();
//         } catch (Exception e) {
//             System.out.println("Database connection failed or insert failed.");
//             e.printStackTrace();    
//         }
//     }




//     // Update Values In database
//     public void updateUser(String username, String newPassword, int newPhone, String newAddress) {
//         try {
//             Connection con = DriverManager.getConnection(URL, USERNAME, PASSWORD);

//             String sql = "UPDATE ZaraAnns SET Password = ?, Phone = ?, Address = ? WHERE Username = ?";
//             PreparedStatement prep = con.prepareStatement(sql);

//             prep.setString(1, newPassword);
//             prep.setInt(2, newPhone);
//             prep.setString(3, newAddress);
//             prep.setString(4, username); // condition to find the user

//             int rowsAffected = prep.executeUpdate();

//             if (rowsAffected > 0) {
//                 System.out.println("User updated successfully!");
//             } else {
//                 System.out.println("No user found with the given username.");
//             }

//             prep.close();
//             con.close();
//         } catch (Exception e) {
//             System.out.println("Update failed.");
//             e.printStackTrace();
//         }
//     }






//     // For Deletion of a row in DataBase
//     public void deleteUser(String username) {
//         try {
//             Connection con = DriverManager.getConnection(URL, USERNAME, PASSWORD);

//             String sql = "DELETE FROM ZaraAnns WHERE Username = ?";
//             PreparedStatement prep = con.prepareStatement(sql);

//             prep.setString(1, username); // condition to find the user

//             int rowsAffected = prep.executeUpdate();

//             if (rowsAffected > 0) {
//                 System.out.println("User deleted successfully!");
//             } else {
//                 System.out.println("No user found with the given username.");
//             }

//             prep.close();
//             con.close();
//         } catch (Exception e) {
//             System.out.println("Delete failed.");
//             e.printStackTrace();
//         }
//     }




//     // Verification From Database
//     public boolean verify(String username, String password){
//         boolean isValid = false;
        
//         try {
//             // connection succeeded
//             Connection con = DriverManager.getConnection(URL,USERNAME,PASSWORD);
            
//             String sql = "SELECT * FROM ZaraAnns WHERE username=? AND password=?";
//             PreparedStatement preparedStatement = con.prepareStatement(sql);
//             preparedStatement.setString(1, username);
//             preparedStatement.setString(2, password);

//             ResultSet resultSet = preparedStatement.executeQuery();

//             if (resultSet.next()) {
//                 isValid = true;
//             }

//             preparedStatement.close();
//             con.close();

//         } catch (Exception e) {
//             System.out.println("Database connection failed");
//         }

//         return isValid;
//     }

// }
