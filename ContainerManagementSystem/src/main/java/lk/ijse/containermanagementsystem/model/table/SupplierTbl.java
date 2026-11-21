package lk.ijse.containermanagementsystem.model.table;

public class SupplierTbl {
    private String id;
    private String supplier;
    private String contactPerson;
    private String phone;
    private String email;
    private String country;
    private String address;
    

    public SupplierTbl() {
    }

    public SupplierTbl(String id, String supplier, String contactPerson, String phone, String email, String country, String address) {
        this.id = id;
        this.supplier = supplier;
        this.contactPerson = contactPerson;
        this.phone = phone;
        this.email = email;
        this.country = country;
        this.address = address;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getSupplier() {
        return supplier;
    }

    public void setSupplier(String supplier) {
        this.supplier = supplier;
    }

    public String getContactPerson() {
        return contactPerson;
    }

    public void setContactPerson(String contactPerson) {
        this.contactPerson = contactPerson;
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

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "SupplierTbl{" + "id=" + id + ", supplier=" + supplier + ", contactPerson=" + contactPerson + ", phone=" + phone + ", email=" + email + ", country=" + country + ", address=" + address + '}';
    }

    
}
