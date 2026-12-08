
import java.util.*;

// Contact class represents an individual contact
class Contact {

    // Private variables for encapsulation
    private String name;
    private String phoneNumber;
    private String email;

    // Constructor to initialize contact details
    Contact(String name, String phoneNumber, String email) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    // Getter methods to access contact details
    public String getName() {
        return name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    // Setter methods to update contact details
    public void setName(String name) {
        this.name = name;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // Display contact information
    public void displayContact() {
        System.out.println("-----------------------------");
        System.out.println("Name: " + name);
        System.out.println("Phone: " + phoneNumber);
        System.out.println("Email: " + email);
    }
}

// Main class of the Contact Management App
public class ContactManagementApp {

    // Scanner to accept user input
    static Scanner sc = new Scanner(System.in);

    // ArrayList to store contact objects
    static ArrayList<Contact> contacts = new ArrayList<>();

    // Main method - program execution starts here
    public static void main(String[] args) {

        // Display menu until the user chooses to exit
        while (true) {

            System.out.println("\n===== CONTACT MANAGEMENT APP =====");
            System.out.println("1. Add Contact");
            System.out.println("2. View All Contacts");
            System.out.println("3. Search Contact");
            System.out.println("4. Update Contact");
            System.out.println("5. Delete Contact");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            // Perform operation based on user choice
            switch (choice) {

                case 1:
                    addContact();
                    break;

                case 2:
                    viewContacts();
                    break;

                case 3:
                    searchContact();
                    break;

                case 4:
                    updateContact();
                    break;

                case 5:
                    deleteContact();
                    break;

                case 6:
                    System.out.println("Thank you for using the app!");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // Method to add a new contact
    static void addContact() {

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Phone Number: ");
        String phone = sc.nextLine();

        // Check whether phone number already exists
        if (findContact(phone) != null) {
            System.out.println("Phone number already exists!");
            return;
        }

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        // Create a new Contact object
        Contact contact = new Contact(name, phone, email);

        // Add contact to ArrayList
        contacts.add(contact);

        System.out.println("Contact added successfully!");
    }

    // Method to display all contacts
    static void viewContacts() {

        if (contacts.isEmpty()) {
            System.out.println("No contacts available!");
            return;
        }

        System.out.println("\n===== SAVED CONTACTS =====");

        // Display every contact in the list
        for (Contact contact : contacts) {
            contact.displayContact();
        }
    }

    // Method to search a contact by name or phone number
    static void searchContact() {

        System.out.print("Enter name or phone number: ");
        String search = sc.nextLine();

        boolean found = false;

        // Search through all saved contacts
        for (Contact contact : contacts) {

            if (contact.getName().equalsIgnoreCase(search)
                    || contact.getPhoneNumber().equals(search)) {

                contact.displayContact();
                found = true;
            }
        }

        if (!found) {
            System.out.println("Contact not found!");
        }
    }

    // Method to find a contact using phone number
    static Contact findContact(String phone) {

        for (Contact contact : contacts) {
            if (contact.getPhoneNumber().equals(phone)) {
                return contact;
            }
        }

        return null;
    }

    // Method to update an existing contact
    static void updateContact() {

        System.out.print("Enter phone number of contact: ");
        String phone = sc.nextLine();

        Contact contact = findContact(phone);

        if (contact == null) {
            System.out.println("Contact not found!");
            return;
        }

        System.out.print("Enter New Name: ");
        String name = sc.nextLine();

        System.out.print("Enter New Phone Number: ");
        String newPhone = sc.nextLine();

        // Prevent duplicate phone numbers
        Contact existing = findContact(newPhone);

        if (existing != null && existing != contact) {
            System.out.println("Phone number already exists!");
            return;
        }

        System.out.print("Enter New Email: ");
        String email = sc.nextLine();

        // Update contact details
        contact.setName(name);
        contact.setPhoneNumber(newPhone);
        contact.setEmail(email);

        System.out.println("Contact updated successfully!");
    }

    // Method to delete a contact
    static void deleteContact() {

        System.out.print("Enter phone number to delete: ");
        String phone = sc.nextLine();

        Contact contact = findContact(phone);

        if (contact != null) {
            contacts.remove(contact);
            System.out.println("Contact deleted successfully!");
        } else {
            System.out.println("Contact not found!");
        }
    }
}
