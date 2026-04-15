package com.bridgelabz.addressbook.model;

public class AddressBookModel {

    private int id;
    private String name;
    private String city;

    public AddressBookModel(int id, String name, String city) {

        this.id = id;
        this.name = name;
        this.city = city;

    }

    public int getId() {

        return id;

    }

    public String getName() {

        return name;

    }

    public String getCity() {

        return city;

    }

    public void setName(String name) {

        this.name = name;

    }

    public void setCity(String city) {

        this.city = city;

    }
}