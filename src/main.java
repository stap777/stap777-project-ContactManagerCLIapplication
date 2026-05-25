import java.util.ArrayList;
import java.util.Scanner;

class Contact {

    String name;
    String phone;
    String email;

    public Contact(String a, String b, String c) {
        name = a;
        phone = b;
        email = c;
    }

    public String toString() {
        return name + " | " + phone + " | " + email;
    }
}

class ContactManager {

    ArrayList<Contact> contacts = new ArrayList<>();

    void addContact(Scanner sc) {

        System.out.println("input Name");
        String name = sc.nextLine();

        System.out.println("input Phone no.");
        String phone = sc.nextLine();

        System.out.println("input Email");
        String email = sc.nextLine();

        Contact c = new Contact(name, phone, email);

        contacts.add(c);
    }

    void viewContacts() {

        if (contacts.isEmpty()) {
            System.out.println("no Contacts found");
        }
        else {
            for (int i = 0; i < contacts.size(); i++) {
                System.out.println((i + 1) + ") " + contacts.get(i));
            }
        }
    }

    void removeContact(Scanner sc) {
        
        if (contacts.isEmpty()) {
            System.out.println("no Contacts found");
        }
        else {
            for (int i = 0; i < contacts.size(); i++) {
                System.out.println(contacts.get(i));
            }
            int Remove = sc.nextInt();
            sc.nextLine();
            
            if (Remove > contacts.size()) {
                System.out.println("no contact found with given index");
            }
            else {
                contacts.remove(Remove - 1);
            }
        }
    }

    void searchContacts(Scanner sc) {
        
        if (contacts.isEmpty()) {
            System.out.println("no Contacts found");
        }
        else {
            String find = sc.nextLine();

            boolean found = false;
            for (int i = 0; i < contacts.size(); i++) {
                if (contacts.get(i).name.equalsIgnoreCase(find)) {
                    System.out.println(contacts.get(i));
                    found = true;
                    break;
                }
            }
            if (!found) {
                System.out.println("no contact found with given name");
            }
        }
    }
}
public class main {

    static void printlist(ArrayList<String> menu) {
        for (int i = 0; i < menu.size(); i++) {
            System.out.println(menu.get(i));
        }
    }

    public static void main(String [] args) {

        Scanner sc = new Scanner(System.in);

        ContactManager cm = new ContactManager();

        ArrayList<String> menu = new ArrayList<>();

        System.out.println("MENU");
        menu.add("(1) Add Contact");
        menu.add("(2) View Contacts");
        menu.add("(3) Remove Contacts");
        menu.add("(4) Search Contact");
        menu.add("(5) Exit");

        while (true) {
            printlist(menu);
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                cm.addContact(sc);
            }

            else if (choice == 2) {
                cm.viewContacts();
            }  

            else if (choice == 3) {
                cm.removeContact(sc);
            }
            else if (choice == 4) {
                cm.searchContacts(sc);
            }
            else if (choice == 5) {
                System.out.println("Exiting...");
                break;    
            }
            else {
                System.out.println("invalid input");
            }
            
        }
    }
}