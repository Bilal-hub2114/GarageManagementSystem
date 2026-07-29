import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;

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
    public void listAllVehicles(){
        String query= "SELECT * FROM vehicles";

        try(Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt= conn.prepareStatement(query);
        ResultSet rs= pstmt.executeQuery()){
            System.out.println("\n --- KAYITLI MÜŞTERİ LİSTESİ");
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String phone = rs.getString("phone");
                System.out.println("ID: "+ id +" | Ad: "+name +" | Telefon: "+ phone );

            }
            System.out.println("---------------------------------------");
        }
        catch(SQLException e){
            System.out.println("Müşteriler listelenriken hata oluştu!");
            e.printStackTrace();
        }
    }
}
