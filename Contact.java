package com.prarthana;

import java.util.ArrayList;
import java.util.Scanner;

class Contact {
    private String name;
    private String phone;
    private String email;

    public Contact(String name, String phone, String email) {
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "Name: " + name + ", Phone: " + phone + ", Email: " + email;
    }
}

 class ContactManager {
    private static ArrayList<Contact> contacts = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n--- Contact Management System ---");
            System.out.println("1. Add Contact");
            System.out.println("2. View Contacts");
            System.out.println("3. Update Contact");
            System.out.println("4. Delete Contact");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    addContact();
                    break;
                case 2:
                    viewContacts();
                    break;
                case 3:
                    updateContact();
                    break;
                case 4:
                    deleteContact();
                    break;
                case 5:
                    System.out.println("Exiting... Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 5);
    }

    private static void addContact() {
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Phone: ");
        String phone = scanner.nextLine();
        System.out.print("Enter Email: ");
        String email = scanner.nextLine();
        contacts.add(new Contact(name, phone, email));
        System.out.println("Contact added successfully!");
    }

    private static void viewContacts() {
        if (contacts.isEmpty()) {
            System.out.println("No contacts found!");
        } else {
            System.out.println("\n--- Contact List ---");
            for (int i = 0; i < contacts.size(); i++) {
                System.out.println((i + 1) + ". " + contacts.get(i));
            }
        }
    }

    private static void updateContact() {
        viewContacts();
        if (!contacts.isEmpty()) {
            System.out.print("Enter contact number to update: ");
            int index = scanner.nextInt();
            scanner.nextLine();
            if (index > 0 && index <= contacts.size()) {
                Contact contact = contacts.get(index - 1);
                System.out.print("Enter new Name (leave blank to keep same): ");
                String name = scanner.nextLine();
                if (!name.isEmpty()) contact.setName(name);

                System.out.print("Enter new Phone (leave blank to keep same): ");
                String phone = scanner.nextLine();
                if (!phone.isEmpty()) contact.setPhone(phone);

                System.out.print("Enter new Email (leave blank to keep same): ");
                String email = scanner.nextLine();
                if (!email.isEmpty()) contact.setEmail(email);

                System.out.println("Contact updated successfully!");
            } else {
                System.out.println("Invalid contact number!");
            }
        }
    }

    private static void deleteContact() {
        viewContacts();
        if (!contacts.isEmpty()) {
            System.out.print("Enter contact number to delete: ");
            int index = scanner.nextInt();
            if (index > 0 && index <= contacts.size()) {
                contacts.remove(index - 1);
                System.out.println("Contact deleted successfully!");
            } else {
                System.out.println("Invalid contact number!");
            }
        }
    }
}
