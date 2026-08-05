import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;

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
    public void listAllCustomers(){
        String query = "SELECT * FROM customers";

        try(Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement(query);
        ResultSet rs= pstmt.executeQuery()){
            System.out.println("\n --- KAYITLI MÜŞTERİ LİSTESİ ---");
            while(rs.next()){
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String phone = rs.getString("phone");
                System.out.println("ID: "+ id + " | Ad: "+ name+" | Telefon: "+ phone);


            }
            System.out.println("---------------------------------------");

        }
        catch (SQLException e){
            System.out.println("Müşteriler listelenirken hata oluştu!");
            e.printStackTrace();
        }
    }
    public void updateCustomerPhone(int customerId, String newPhone){
        String query = "UPDATE customers SET phone = ? WHERE id = ?";

        try(Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement(query)){

            pstmt.setString(1,newPhone);
            pstmt.setInt(2,customerId);

            int rowsAffected = pstmt.executeUpdate();

            if(rowsAffected > 0){
                System.out.println(customerId+" ID' li müşterinizin telefon numarası başarıyla güncellendi.");

            }
            else{
                System.out.println("Sistemde "+ customerId + " ID' sine sahip müşteri bulunamadı!");
            }

        }
        catch(SQLException e){
            System.out.println("Müşterinin numarası güncellenirken motor tekledi!");
            e.printStackTrace();
        }
    }
}
