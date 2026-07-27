import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class CustomerDAO {
    public void addCustomer(Customer customer){
        String query = "INSERT INTO customers (name, phone) VALUES (?,?)";

        try(Connection conn= DatabaseConnection.getConnection();
        PreparedStatement pstmt= conn.prepareStatement(query)){
            pstmt.setString(1,customer.getName());
            pstmt.setString(2,customer.getPhone());
            pstmt.executeUpdate();
            System.out.println("Müşteri veritabanına başarıyla eklendi: "+customer.getName());

        }
        catch(SQLException e){
            System.out.println("Müşteri eklenirken hata oluştu!");
            e.printStackTrace();
        }
    }
}
