public class Customer {
    private String name;
    private String surname;
    private int id;
    private String phone;

    public Customer(){

    }
    public Customer(String name, String surname, int id, String phone) {
        this.name = name;
        this.surname = surname;
        this.id = id;
        this.phone = phone;
    }

    public String getPhone() {
        return phone;
    }

    public int getId() {
        return id;
    }

    public String getSurname() {
        return surname;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
