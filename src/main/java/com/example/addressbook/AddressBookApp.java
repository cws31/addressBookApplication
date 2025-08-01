package com.example.addressbook;

import com.example.addressbook.controller.ContactController;
import com.example.addressbook.model.Contact;

import java.util.Scanner;

public class AddressBookApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ContactController controller = new ContactController();

        while (true) {
            System.out.println("\n===== Address Book Menu =====");
            System.out.println("1. Add Contact");
            System.out.println("2. Edit Contact");
            System.out.println("3. Delete Contact");
            System.out.println("4. Search Contact");
            System.out.println("5. Sort Contacts");
            System.out.println("6. List All Contacts");
            System.out.println("0. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Phone: ");
                    String phone = sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    System.out.print("Address: ");
                    String address = sc.nextLine();
                    controller.addContact(new Contact(name, phone, email, address));
                }
                case 2 -> {
                    System.out.print("Enter name to edit: ");
                    String oldName = sc.nextLine();
                    System.out.print("New Name: ");
                    String name = sc.nextLine();
                    System.out.print("New Phone: ");
                    String phone = sc.nextLine();
                    System.out.print("New Email: ");
                    String email = sc.nextLine();
                    System.out.print("New Address: ");
                    String address = sc.nextLine();
                    controller.editContact(oldName, new Contact(name, phone, email, address));
                }
                case 3 -> {
                    System.out.print("Enter name to delete: ");
                    String name = sc.nextLine();
                    controller.deleteContact(name);
                }
                case 4 -> {
                    System.out.print("Search by Name/Phone/Email: ");
                    String keyword = sc.nextLine();
                    controller.search(keyword);
                }
                case 5 -> {
                    System.out.print("Sort by (name/phone/email): ");
                    String sortKey = sc.nextLine();
                    controller.sortBy(sortKey);
                }
                case 6 -> controller.listContacts();
                case 0 -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }
}
