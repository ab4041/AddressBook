package com.bridgelabz.addressbook.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/addressbook")
public class AddressBookController {

    @GetMapping
    public ResponseEntity<String> getAllContacts() {

        return ResponseEntity.ok("Retrieved all contacts");

    }

    @GetMapping("/{id}")
    public ResponseEntity<String> getContactById(@PathVariable int id) {

        return ResponseEntity.ok("Retrieved contact with ID: " + id);

    }

    @PostMapping
    public ResponseEntity<String> addContact() {

        return ResponseEntity.ok("Contact added successfully");

    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateContact(@PathVariable int id) {

        return ResponseEntity.ok("Contact updated successfully");

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteContact(@PathVariable int id) {

        return ResponseEntity.ok("Contact deleted successfully");

    }
}