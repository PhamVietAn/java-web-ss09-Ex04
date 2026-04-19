package ra.edu.ex04.model;


public class SellerForm {
    private String name;
    private String email;
    private String shopName;
    private String address;

    public SellerForm() {
    }

    public SellerForm(String name, String email, String shopName, String address) {
        this.name = name;
        this.email = email;
        this.shopName = shopName;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getShopName() {
        return shopName;
    }

    public void setShopName(String shopName) {
        this.shopName = shopName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}