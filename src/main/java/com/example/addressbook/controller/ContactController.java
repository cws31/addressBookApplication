package com.example.addressbook.controller;

import com.example.addressbook.model.Contact;
import com.example.addressbook.view.ContactView;

import java.util.*;
import java.util.stream.Collectors;

public class ContactController {
    private List<Contact> contacts = new ArrayList<>();
    private ContactView view = new ContactView();

    public void addContact(Contact contact) {
        contacts.add(contact);
        view.showMessage("Contact added.");
    }

    public void editContact(String name, Contact updatedContact) {
        for (int i = 0; i < contacts.size(); i++) {
            if (contacts.get(i).getName().equalsIgnoreCase(name)) {
                contacts.set(i, updatedContact);
                view.showMessage("Contact updated.");
                return;
            }
        }
        view.showMessage("Contact not found.");
    }

    public void deleteContact(String name) {
        boolean removed = contacts.removeIf(c -> c.getName().equalsIgnoreCase(name));
        view.showMessage(removed ? "Contact deleted." : "Contact not found.");
    }

    public void search(String keyword) {
        List<Contact> result = contacts.stream()
            .filter(c -> c.getName().equalsIgnoreCase(keyword) ||
                         c.getPhone().equalsIgnoreCase(keyword) ||
                         c.getEmail().equalsIgnoreCase(keyword))
            .collect(Collectors.toList());
        view.showContacts(result);
    }

    public void sortBy(String criteria) {
        Comparator<Contact> comparator = switch (criteria.toLowerCase()) {
            case "name" -> Comparator.comparing(Contact::getName);
            case "phone" -> Comparator.comparing(Contact::getPhone);
            case "email" -> Comparator.comparing(Contact::getEmail);
            default -> null;
        };

        if (comparator != null) {
            contacts.sort(comparator);
            view.showMessage("Contacts sorted by " + criteria + ":");
            view.showContacts(contacts);
        } else {
            view.showMessage("Invalid sort criteria.");
        }
    }

    public void listContacts() {
        view.showContacts(contacts);
    }
}
