/*
 * ContactManager.java
 * author: hummer49
 * 
*/
import java.util.ArrayList;
import java.util.Scanner;

public class ContactManager {
    private ArrayList<Contact> Contacts;
    // methods
    public void addContact(Contact contact){
        this.Contacts.add(contact);
    }
    private Scanner scanner;
    public void addContact(){
        Contact contact = new Contact();
        // Get input from command line
        // Scanner scanner = new Scanner(System.in);
        do {
            System.out.println("Enter Name: ");
            String name = scanner.nextLine();
            try {
                contact.setName(name);
                break;
            } catch (Exception e) {
                System.err.println("Error: Try again!");
                continue;
            }
        } while (true);
        do {
            System.out.println("Enter Phone number: ");
            String phoneNumber = scanner.nextLine();
            try {
                contact.setPhoneNumber(phoneNumber);
                break;
            } catch (Exception e) {
                System.err.println("Error: Try again!");
                continue;
            }
        } while (true);
        do {
            System.out.println("Enter Email: ");
            String email = scanner.nextLine();
            try {
                contact.setEmail(email);
                break;
            } catch (Exception e) {
                System.err.println("Error: Try again!");
                continue;
            }
        } while (true);
        // Contact contact = new Contact(name, phoneNumber, email);
        this.Contacts.add(contact);
    }
    public void closeScanner() {
        if (this.scanner != null) {
            this.scanner.close();
            System.out.println("Scanner closed.");
        }
    }
    public void displayContacts(){
        for(Contact contact: this.Contacts){
            System.out.println(contact.toString());
        }
    }
    // Constructor
    ContactManager(){
        this.Contacts = new ArrayList<>();
        this.scanner = new Scanner(System.in);
    }
    public static void main(String[] args) {
        ContactManager CM = new ContactManager();
        System.out.println("Welcome to Simple Contact Manager");
        for(int i=0; i < 2; i++){
            System.out.println("Adding new contact:");
            CM.addContact();
        }
        CM.displayContacts();
        CM.closeScanner();
    }
}





