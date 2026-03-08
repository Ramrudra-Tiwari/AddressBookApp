package com.addressbook.addressbook.main;
import java.util.*;

import com.addressbook.addressbook.model.AddressBook;
import com.addressbook.addressbook.model.AddressBookSystem;
import com.addressbook.addressbook.model.Contact;

public class AddressBookMain {
	static Scanner sc = new Scanner(System.in);
	static AddressBookSystem system = new AddressBookSystem();
	
	public static void main(String[] args) {
		AddressBook addressBook = new AddressBook();
		while(true) {
			System.out.println("\n--------------------Address Book System App--------------------");
			System.out.println("Add Contact -> Enter '1': ");
			System.out.println("Update Contact -> Enter '2': ");
			System.out.println("Delete Contact -> Enter '3': ");
			System.out.println("View All Contact -> Enter '4': ");
			System.out.println("Search person by city -> Enter '5': ");
			System.out.println("View person by state -> Enter '6': ");
			System.out.println("Count Contact by city -> Enter '7': ");
			System.out.println("Exit -> Enter '0': ");
			System.out.println("--------------------------------------------------");
			
			int choise = sc.nextInt();
			sc.nextLine();
			
			if(choise==0) {
				System.out.println("Thanks for using our services!");
				break;
			}
			
			switch(choise) {
				case 1:
					System.out.println("--Welcome to Address Book Program--");
					System.out.println("Enter AddressBook name: ");
			        String bookName = sc.nextLine();

			        system.addAddressBook(bookName);

			        addressBook = system.getAddressBook(bookName);

			        // Add contact
			        addressBook.addContact(takeInput());
					break;
				case 2:
					System.out.println("Enter first name to edit contact: ");
					String updateName = sc.nextLine();
					
					if(!addressBook.findByName(updateName)) {
						System.out.println("First name not found! so we can't update!");
						return;
					}else {
						addressBook.editContactByName(updateName, takeInput());
					}
					break;
				case 3:
					System.out.println("Enter first name to delete contact : ");
					String deleteName = sc.nextLine();
					
					if(!addressBook.findByName(deleteName)) {
						System.out.println("First name not found! so we can't delete");
						return;
					}else {
						addressBook.deleteContactByName(deleteName);		
					}
					break;
				case 4: 
					addressBook.getAllContact();
					break;
				case 5:
					System.out.println("Enter person first name and last name");
					String name = sc.nextLine();
					System.out.println("Enter city name to search: ");
					String city = sc.nextLine();
					addressBook.searchPerson(name, city);
				case 6:
					System.out.println("Enter the state name: ");
					String statemName = sc.nextLine();
					addressBook.viewByState(statemName);
				case 7:
					System.out.println("Enter city name: ");
					String cityName = sc.next();
					addressBook.countNumberByCity(cityName);
				default:
					System.out.println("Invalid choise!");
			}
		}
	}
	
	public static Contact takeInput() {
		System.out.println("Enter first name: ");
		String firstName = sc.nextLine();
		
		
		System.out.println("Enter last name: ");
		String lastName = sc.nextLine();
		
		//check equals
		
		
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