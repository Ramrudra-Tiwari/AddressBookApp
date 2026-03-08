package com.addressbook.addressbook.main;
import java.util.*;

import com.addressbook.addressbook.model.AddressBook;
import com.addressbook.addressbook.model.AddressBookSystem;
import com.addressbook.addressbook.model.Contact;

public class AddressBookMain {
	static Scanner sc = new Scanner(System.in);
	static AddressBookSystem system = new AddressBookSystem();
	
	public static void main(String[] args) {
		System.out.println("--Welcome to Address Book Program--");

        // Create AddressBook
        System.out.println("Enter AddressBook name: ");
        String bookName = sc.nextLine();

        system.addAddressBook(bookName);

        AddressBook addressBook = system.getAddressBook(bookName);

        // Add contact
        addressBook.addContact(takeInput());
        		
		System.out.println("Enter first name to edit contact: ");
		String updateName = sc.nextLine();
		
		if(!addressBook.findByName(updateName)) {
			System.out.println("First name not found! so we can't update!");
			return;
		}else {
			addressBook.editContactByName(updateName, takeInput());
		}
		
		System.out.println("Enter first name to delete contact : ");
		String deleteName = sc.nextLine();
		
		if(!addressBook.findByName(deleteName)) {
			System.out.println("First name not found! so we can't delete");
			return;
		}else {
			addressBook.deleteContactByName(deleteName);		
		}
	}
	
	public static Contact takeInput() {
		System.out.println("Enter first name: ");
		String firstName = sc.nextLine();
		
		System.out.println("Enter last name: ");
		String lastName = sc.nextLine();
		
		System.out.println("Enter address: ");
		String address = sc.nextLine();
		
		System.out.println("Enter city name: ");
		String city = sc.nextLine();
		
		System.out.println("Enter state name: ");
		String state = sc.nextLine();
		
		System.out.println("Enter zip: ");
		String zip = sc.next();
		sc.nextLine();
		
		System.out.println("Enter phone number: ");
		String phoneNumber = sc.nextLine();
		
		System.out.println("Enter email: ");
		String email = sc.nextLine();
		
		return new Contact(firstName, lastName, address, city, state, zip, phoneNumber, email);
	}
}