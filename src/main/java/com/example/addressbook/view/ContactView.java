package com.example.addressbook.view;

import com.example.addressbook.model.Contact;
import java.util.List;

public class ContactView {
    public void showContacts(List<Contact> contacts) {
        if (contacts.isEmpty()) {
            System.out.println("No contacts to show.");
        } else {
            for (Contact c : contacts) {
                System.out.println(c);
            }
        }
    }

    public void showMessage(String message) {
        System.out.println(message);
    }
}
