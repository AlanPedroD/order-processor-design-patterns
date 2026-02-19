package br.com.alan.processordesignpatterns.domain;

public class Address {

    private String street;
    private String number;
    private String district;
    private String city;
    private String zip;

    public Address(String street, String number, String district, String city, String zip) {
        this.street = street;
        this.number = number;
        this.district = district;
        this.city = city;
        this.zip = zip;
    }

    public String getStreet() {
        return street;
    }

    public String getNumber() {
        return number;
    }

    public String getDistrict() {
        return district;
    }

    public String getCity() {
        return city;
    }

    public String getZip() {
        return zip;
    }
}
