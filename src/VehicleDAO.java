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
    public void listVehiclesWithOwners(){
        String query =" SELECT "+ " c.name AS customer_name, " + " c.phone AS customer_phone,"+" v.id AS vehicle_id,"+" v.plate_number,"+" v.brand,"+"v.model"+" FROM vehicles v "+ "INNER JOIN customers c ON v.customer_id = c.id";

        try(Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement(query);
        ResultSet rs = pstmt.executeQuery()){
            System.out.println("\n --- MASTER GARAJ RAPORU (ARAÇ & SAHİP EŞLEŞMESİ) ---");

            while (rs.next()){
                int vehicleId= rs.getInt("vehicle_id");
                String ownerName = rs.getString("customer_name");
                String ownerPhone = rs.getString("customer_phone");
                String plate = rs.getString("plate_number");
                String brandModel= rs.getString("brand")+ " "+ rs.getString("model");
                System.out.println("ARAÇ ID: "+ vehicleId + " | Plaka: "+ plate + " ("+ brandModel+") ");
                System.out.println("Araç Sahibi: "+ ownerName +" - TEL: "+ownerPhone);
                System.out.println("---------------------------------------");

            }
            System.out.println("---------------------------------------");

        }
        catch(SQLException e){
            System.out.println("Master liste çekilirken motor tekledi!");
            e.printStackTrace();
        }
    }
    public void deleteVehicle(int vehicleId){
        String query = "DELETE FROM vehicles WHERE id = ?";

        try(Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt= conn.prepareStatement(query)){
            pstmt.setInt(1,vehicleId);
            int rowsAffected = pstmt.executeUpdate();
            if(rowsAffected>0){
                System.out.println(vehicleId + " ID' li araç garajdan başarıyla taburcu edildi (Sistemden silindi)!");
            }
            else{
                System.out.println(" Garajda "+vehicleId+ " ID' sine sahip bir araç bulunamadı.");
            }
        }
        catch(SQLException e){
            System.out.println("Araç taburcu edilirken motor tekledi!");
            e.printStackTrace();
        }
    }
    public void listAllVehicles(){
        String query= "SELECT * FROM vehicles";

        try(Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt= conn.prepareStatement(query);
        ResultSet rs= pstmt.executeQuery()){
            System.out.println("\n --- GARAJDAKİ ARAÇLAR LİSTESİ ---");
            while (rs.next()) {
                int id = rs.getInt("id");
                int customerId = rs.getInt("customer_id");
                String plate = rs.getString("plate_number");
                String brand = rs.getString("brand");
                String model = rs.getString("model");
                System.out.println("ARAÇ ID: "+ id +" | Sahip ID: "+customerId +" | Plaka: "+ plate + " | Marka: " +brand+" "+ model);

            }
            System.out.println("---------------------------------------");
        }
        catch(SQLException e){
            System.out.println("Müşteriler listelenriken hata oluştu!");
            e.printStackTrace();
        }
    }
}
