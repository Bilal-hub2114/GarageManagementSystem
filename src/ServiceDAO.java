import java.sql.SQLException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;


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
    public void listServicesByVehicle(int vehicleId){
        String query ="SELECT * FROM service_records WHERE vehicle_id = ?";
        
        try(Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt= conn.prepareStatement(query)){

            pstmt.setInt(1,vehicleId);

            try(ResultSet rs= pstmt.executeQuery()){
                System.out.println("\n ---ARAÇ SERVİS GEÇMİŞİ (Araç ID: "+vehicleId+") ---");

                double totalPrice = 0;
                boolean hasRecord = false;

                while (rs.next()){
                    hasRecord = true;
                    String serviceName =rs.getString("service_name");
                    String description = rs.getString("description");
                    double price = rs.getDouble("price");

                    totalPrice += price;
                    System.out.println("İşlem: "+serviceName+" | Fiyat: "+ price +" TL");
                    System.out.println("Detay: "+ description);
                    System.out.println("---------------------------------------");
                }
                if(!hasRecord){
                    System.out.println("Bu araca ait henüz bir servis kaydı bulunmamaktadır.");
                }
                else{
                    System.out.println("Toplam Tutar: "+totalPrice);

                }
                System.out.println("---------------------------------------");
            }
        }
        catch(SQLException e){
                System.out.println("Servis geçmişi okunuduğunda motor tekledi!");
                e.printStackTrace();
        }
    }
}
