package gr.aueb.cf.ch11;

public class Customer {
    private int id;
    private String name;
    private String surname;
    private String taxNumber;
    private String phoneNumber;
    private String region;
    private String prefecture;
    private String city;
    private String address;
    private String postalCode;

    public Customer() {
    }

    public Customer(int id, String name, String surname, String taxNumber, String phoneNumber, String region, String prefecture, String city, String address, String postalCode) {
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.taxNumber = taxNumber;
        this.phoneNumber = phoneNumber;
        this.region = region;
        this.prefecture = prefecture;
        this.city = city;
        this.address = address;
        this.postalCode = postalCode;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getTaxNumber() {
        return taxNumber;
    }

    public void setTaxNumber(String taxNumber) {
        this.taxNumber = taxNumber;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getPrefecture() {
        return prefecture;
    }

    public void setPrefecture(String prefecture) {
        this.prefecture = prefecture;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }
}