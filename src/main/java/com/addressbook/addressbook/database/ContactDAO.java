package com.addressbook.addressbook.database;


import com.addressbook.addressbook.model.Contact;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/*
 DAO Layer
 Responsible for interacting with database
 Retrieves contacts from CONTACT table
*/

public class ContactDAO {

	
	  public static void add (Contact contacts,String addressBookName) {
    	
    	  try {
    		 Connection con = DBConnection.getConnection();
    		  String url = "Insert into contact (first_name,last_name,address,city,state,zip,phone_no,email) values(?,?,?,?,?,?,?,?)";
    		  
    		  PreparedStatement per = con.prepareStatement(url);
    		  per.setString(1,contacts.getFirstName());
    		  per.setString(2,contacts.getLastName());
    		  per.setString(3,contacts.getAddress());
    		  per.setString(4,contacts.getCity());
    		  per.setString(5,contacts.getState());
    		  per.setString(6,contacts.getZip());
    		  per.setString(7, contacts.getPhoneNumber());
    		  per.setString(8,contacts.getEmail());
    		  int s = per.executeUpdate();
    		  
    	  }catch(Exception e) {
    		  System.out.println(e.getMessage());
    	  }
    	 
      }
    public List<Contact> getAllContacts() {

        List<Contact> contacts = new ArrayList<>();

        String query = "SELECT * FROM CONTACT";

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(query);
                ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                String firstName = rs.getString("firstName");
                String lastName = rs.getString("lastName");
                String address = rs.getString("address");
                String city = rs.getString("city");
                String state = rs.getString("state");
                String zip = rs.getString("zip");
                String phoneNumber = rs.getString("phoneNumber");
                String email = rs.getString("email");

                // Convert DB row → Contact Object
                Contact contact = new Contact(
                        firstName,
                        lastName,
                        address,
                        city,
                        state,
                        zip,
                        phoneNumber,
                        email
                );

                contacts.add(contact);
            }

        } catch (Exception e) {
            System.out.println("Error retrieving contacts from database.");
            e.printStackTrace();
        }

        return contacts;
    }
    
    public static void UpdateDetailInDatabase(String name, Contact contacts) {
  	  try {
  		 Connection con = DBConnection.getConnection();
  		  String query = "Update contact set last_name = ? , address = ? , city = ? , state = ? , zip = ? ,phone_no = ? , email = ? where first_name = ?";
  		  PreparedStatement per = con.prepareStatement(query);
  		  per.setString(1,contacts.getLastName());
  		  per.setString(2,contacts.getAddress());
  		  per.setString(3,contacts.getCity());
  		  per.setString(4,contacts.getState());
  		  per.setString(5,contacts.getZip());
  		  per.setString(6, contacts.getPhoneNumber());
  		  per.setString(7,contacts.getEmail());
  		  per.setString(8, name);
  		  int set = per.executeUpdate();
  	  }catch(Exception e) {
  		  System.out.println(e.getMessage());
  	  }
    }

}