package lk.ijse.containermanagementsystem.model.table;

public class CustomerTbl {
    private String id;
    private String name;
    private String company;
    private String phone;
    private String email;
    private String country;
    private String address;

    public CustomerTbl() {
    }

    public CustomerTbl(String id, String name, String company, String phone, String email, String country, String address) {
        this.id = id;
        this.name = name;
        this.company = company;
        this.phone = phone;
        this.email = email;
        this.country = country;
        this.address = address;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    @Override
    public String toString() {
        return "CustomerTbl{" + "id=" + id + ", name=" + name + ", company=" + company + ", phone=" + phone + ", email=" + email + ", country=" + country + ", address=" + address + '}';
    }
    
    
    
}
