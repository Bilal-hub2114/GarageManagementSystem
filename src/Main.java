import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        CustomerDAO customerDAO = new CustomerDAO();
        VehicleDAO vehicleDAO = new VehicleDAO();
        ServiceDAO serviceDAO = new ServiceDAO();

        boolean systemRunning = true;

        System.out.println("Garaj Yönetim Sistemine Hoş Geldiniz! ");

        while(systemRunning){

            System.out.println("\n ======================================");
            System.out.println("1 - Yeni Müşteri Ekle");
            System.out.println("2 - Garaja Yeni Arak Çek");
            System.out.println("3 - Araca İşlem/Yazılım Kaydı Gir");
            System.out.println("4 - Tüm Müşteri ve Araçları Listele");
            System.out.println("5 - Aracın Servis Geçmişini ve Toplam Faturayı Göster");
            System.out.println("6 - Araçları Sahip Bilgileriyle Listele (Master Rapor)");
            System.out.println("7 - Aracı Garajdan Taburcu Et (Sistemden Sil)");
            System.out.println("8 - Müşteri Telefon Numarasını ve ID' sini Güncelle");

            System.out.println("0 - Sistemi Kapat");
            System.out.println(" ======================================");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch(choice){
                case 1:
                    System.out.println("Müşteri Adı Soyadı: ");
                    String name = scanner.nextLine();
                    System.out.println("Telefon Numarası: ");
                    String phone = scanner.nextLine();

                    Customer newCustomer = new Customer();
                    newCustomer.setName(name);
                    newCustomer.setPhone(phone);

                    customerDAO.addCustomer(newCustomer);
                    break;
                case 2:
                    System.out.println("Müşteri ID (Aracın zimmetleneceği kişi): ");
                    int customerId= scanner.nextInt();
                    scanner.nextLine();

                    System.out.println("Araç Plakası: ");
                    String plate = scanner.nextLine();
                    System.out.println("Marka: ");
                    String brand = scanner.nextLine();
                    System.out.println("Model: ");
                    String model = scanner.nextLine();

                    Vehicle newVehicle = new Vehicle();
                    newVehicle.setPlateNumber(plate);
                    newVehicle.setBrand(brand);
                    newVehicle.setModel(model);

                    vehicleDAO.addVehicle(newVehicle, customerId);
                    break;
                case 3:
                    System.out.println("İşlem yapılacak Araç ID: ");
                    int vehicleId= scanner.nextInt();
                    scanner.nextLine();

                    System.out.println("Yapılan İşlem (Örn: Stage 1 Yazılım): ");
                    String serviceName = scanner.nextLine();
                    System.out.println("İşlem Detayı: ");
                    String description = scanner.nextLine();
                    System.out.println("Fiyat (TL): ");
                    double price = scanner.nextDouble();

                    serviceDAO.addService(vehicleId, serviceName,description,price);
                    break;
                case 4:
                    customerDAO.listAllCustomers();
                    vehicleDAO.listAllVehicles();
                    break;
                case 5:
                    System.out.println("Servis geçmişini görmek istediğiniz Araç ID: ");
                    int queryVehicleId= scanner.nextInt();
                    scanner.nextLine();
                    serviceDAO.listServicesByVehicle(queryVehicleId);
                    break;
                case 6:
                    vehicleDAO.listVehiclesWithOwners();
                    break;
                case 7:
                    System.out.println("Garajdan taburcu edilecek (Silinecek) Araç ID: ");
                    int deleteVehicleId = scanner.nextInt();
                    scanner.nextLine();

                    vehicleDAO.deleteVehicle(deleteVehicleId);
                    break;
                case 8:
                    System.out.println("\n --- GÜNCELLEME İÇİN MÜŞTERİ LİSTESİ ---");
                    customerDAO.listAllCustomers();

                    System.out.print("Telefonu güncellenecek Müşteri ID: ");
                    int updateCustomerId= scanner.nextInt();
                    scanner.nextLine();

                    System.out.println("Yeni Telefon Numarası: ");
                    String newPhone = scanner.nextLine();

                    customerDAO.updateCustomerPhone(updateCustomerId, newPhone);
                    break;
                case 0:
                    System.out.println("Sistem kapatalıyor, İyi çalışmalar...");
                    systemRunning = false;
                    break;
                default:
                    System.out.println("Hatalı seçim yaptınız, lütfen tekrar deneyiniz...");



            }
        }
        scanner.close();

    }
}