package com.bridgelabz.addressbook.service;

import com.bridgelabz.addressbook.model.AddressBookModel;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AddressBookService {

    private List<AddressBookModel> contactList = new ArrayList<>();

    public List<AddressBookModel> getContacts() {

        return contactList;

    }

    public void addContact(AddressBookModel contact) {

        contactList.add(contact);

    }
}