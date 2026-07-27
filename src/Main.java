public class Main{
    public static void main(String[] args){


        Customer newCustomer = new Customer();
        newCustomer.setName("Yunus Balık");
        newCustomer.setPhone("0555 456 8789");
        Vehicle newVehicle = new Vehicle();
        newVehicle.setPlateNumber("34 APZ 567");
        newVehicle.setBrand("Volswagen");
        newVehicle.setModel("Golf GTI");

        CustomerDAO customerDAO=new CustomerDAO();

        System.out.println("Sistem başlatıldı, müşteri veritabanına gönderiliyor...");
        customerDAO.addCustomer(newCustomer);

        VehicleDAO vehicleDAO = new VehicleDAO();
        System.out.println("Motor çalışıtırıldı, araç garaja alınıyor...");
        vehicleDAO.addVehicle(newVehicle,1);


    }
}