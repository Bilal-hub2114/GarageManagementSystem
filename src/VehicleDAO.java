import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class VehicleDAO {
    public void addVehicle(Vehicle vehicle, int customerId){
        String query= "INSERT INTO vehicles (customer_id,plate_number,brand,model) VALUES (?,?,?,?)";

        try(Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement(query)){

            pstmt.setInt(1,customerId);
            pstmt.setString(2,vehicle.getPlateNumber());
            pstmt.setString(3,vehicle.getBrand());
            pstmt.setString(4,vehicle.getModel());

            pstmt.executeUpdate();
            System.out.println("Araç garaja başarıyla çekildi. Plaka: "+vehicle.getPlateNumber());

        }
        catch(SQLException e){
            System.out.println("Araç eklenirken motor tekledi!");
            e.printStackTrace();
        }
    }
}
