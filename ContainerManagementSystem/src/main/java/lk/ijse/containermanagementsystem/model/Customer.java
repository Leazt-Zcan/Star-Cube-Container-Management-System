package lk.ijse.containermanagementsystem.model;

public class Customer {
    private int customerId;
    private String customerName;
    private String companyName;
    private String email;
    private String phone;
    private String address;
    private String country;

    public Customer() {
    }

    public Customer(int customerId, String customerName, String companyName, String email, String phone, String address, String country) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.companyName = companyName;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.country = country;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    @Override
    public String toString() {
        return "Customer{" + "customerId=" + customerId + ", customerName=" + customerName + ", companyName=" + companyName + ", email=" + email + ", phone=" + phone + ", address=" + address + ", country=" + country + '}';
    }
    
    
}
