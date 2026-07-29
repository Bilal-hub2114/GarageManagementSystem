import java.sql.SQLException;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class ServiceDAO {
    public void addService(int vehicleId, String serviceName,String description, double price){
        String query= "INSERT INTO service_records (vehicle_id,service_name,description, price) VALUES (?,?,?,?)";

        try(Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement(query)){

            pstmt.setInt(1,vehicleId);
            pstmt.setString(2, serviceName);
            pstmt.setString(3, description);
            pstmt.setDouble(4,price);

            pstmt.executeUpdate();
            System.out.println("Araç işlem kaydı başarıyla gerçekleştirilmiştir...");
        }
        catch(SQLException e){
            System.out.println("İşlem eklenirken hata oluştu!");
            e.printStackTrace();
        }
    }
}
