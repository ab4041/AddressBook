package com.bridgelabz.addressbook.controller;

import com.bridgelabz.addressbook.model.AddressBookModel;
import com.bridgelabz.addressbook.service.AddressBookService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/addressbook")
public class AddressBookController {

    @Autowired
    AddressBookService service;

    @GetMapping
    public ResponseEntity<List<AddressBookModel>> getContacts() {

        return ResponseEntity.ok(service.getContacts());

    }

    @PostMapping
    public ResponseEntity<String> addContact(@RequestBody AddressBookModel contact) {

        service.addContact(contact);

        return ResponseEntity.ok("Contact added successfully");

    }
}