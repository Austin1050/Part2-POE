/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.registeruserpoe;


import java.util.Scanner;

/**
 *
 * @author Tokollo Austin Monama
 */

import java.util.Scanner;
import java.util.Random;
import java.io.FileWriter;
import java.io.IOException;

public class RegisterUserPOE {
    
    static int numMessagesSent = 0;
    static boolean isLoggedIn = false;

    static Scanner input = new Scanner(System.in);

public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
       
        //Declaring Variables
        String username;
        String password;
        String phone;
        
        
        //Welcome message for the user
        System.out.println("\n ------ Welcome to the App,You may create an account ------");
        
        
        //Conditions to guide the user when creating a username
        System.out.println("\n ---- Username Conditions ----");
        System.out.println("-must contain an underscore(_)");
        System.out.println("-Length must be no more than five characters long");
   
        //Prompt for the user to create a username
        System.out.print("Enter username: ");
        username = input.nextLine();
        
        //Conditions to guide the user when creating a password
        System.out.println("\n ---- Password Conditions ----");
        System.out.println("-Must be at least eight characters long");
        System.out.println("-Contain a capital letter");
        System.out.println("-Contain a number");
        System.out.println("-Contain a special character");
        
        //Prompt for the user to create a password
        System.out.print("Create a password: ");
        password = input.nextLine();
        
        //Conditions to guide the user when entering their cell phone number
        System.out.println("\n ---- Cell Phone Number Conditions ----");
        System.out.println("-Must contain the international country code(+27)");
        System.out.println("-Must be no more than 10 characters long");
         
        
        //Prompt for the user to enter thier mobile number
        System.out.print("Enter SA mobile number: ");
        phone = input.nextLine();
        
        if (username.contains("_") && username.length() <=5){
            System.out.println("Username successfully captured");
        }
        else {
            System.out.println("Username is not correctly formatted,please ensure that your username contains an underscore and is no more than five characters in length");
        }
        
        //Regular expression for password
        //Reference:Keith Galli(Youtube Channel)
        //Video URL: https://youtu.be/vsa9GGzMFXQ?si=85ZsboJdy-PuriuP
        if (password.matches("^(?=.*[A-Z])(?=.*\\d)(?=.*[^A-Za-z0-9]).{8,}$")) {
            System.out.println("Password successfully captured");
        }
        else {
            System.out.println("Password not correctly formatted,please ensure that the password contains at least eight characters;a capital letter;a number; and a special character");
        }
        
        //Regular expression for cellphone number
        //Reference:Keith Galli(Youtube Channel)
        //Video URL: https://youtu.be/vsa9GGzMFXQ?si=85ZsboJdy-PuriuP
        if (phone.matches("^\\+27\\d{9}$")) {
            System.out.println("Cellphone successfully added");
        }
        else {
            System.out.println("Cell phone number incorrectly formatted or does not contain international code");
        }
        
        System.out.println("\n*-*-*-*- Welcome To QuickChat -*-*-*-*");

        boolean running = true;
        
        //while loop for menu
        while (running) {
            //Numeric menu for the user to select an option
            System.out.println("\nSelect an option from the menu");
            System.out.println("(1) Register & Login");
            System.out.println("(2) Send Messages");
            System.out.println("(3) Quit");

            System.out.print("Option: ");

            int option = input.nextInt();
            input.nextLine();
            
            //Switch statements for numeric menu
            switch (option) {

                case 1:
                    accountCreation();
                    break;

                case 2:

                    if (isLoggedIn) {
                        sendMessages();
                    } else {
                        System.out.println("Please login first.");
                    }

                    break;

                case 3:

                    System.out.println("Thank you for using QuickChat.");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    //Method where the user creates an account and login before sending messages
    static void accountCreation() {
        
        //Declaring variables which will be used in the account creation
        String username;
        String password;
        String phone;

        System.out.println("\n--- Create Account ---");

        //Prompt for the user to create their username
        System.out.print("Enter username: ");
        username = input.nextLine();
        
        //if-else statement to chech username conditions
        if (username.contains("_") && username.length() <= 5) {

            System.out.println("Username successfully captured");

        } else {

            System.out.println("Username is not correctly formatted");
        }

        // Prompt for the user to create a username
        System.out.print("Create password: ");
        password = input.nextLine();
        
        //if-else statement to check password condtitions
        if (password.matches("^(?=.*[A-Z])(?=.*\\d)(?=.*[^A-Za-z0-9]).{8,}$")) {

            System.out.println("Password successfully captured");

        } else {

            System.out.println("Password not correctly formatted");
        }
        
         
        // Prompt for the user to register their cellphone numbers
        System.out.print("Enter cellphone number (+27): ");
        phone = input.nextLine();
        
        //if-else statement to check cellphone number conditions
        if (phone.matches("^\\+27\\d{9}$")) { //regular expression to check if the user adhered to the cellphone number conditions

            System.out.println("Cellphone successfully added");

        } else {

            System.out.println("Cellphone incorrectly formatted");
        }

        // The user logs in after a successfull account registration
        System.out.println("\n--- Login ---");

        System.out.print("Username: ");
        String loginUsername = input.nextLine();

        System.out.print("Password: ");
        String loginPassword = input.nextLine();

        if (loginUsername.equals(username)
                && loginPassword.equals(password)) {

            isLoggedIn = true;

            System.out.println("Welcome " + username);

        } else {

            System.out.println("Username or password incorrect.");
        }
    }

    //Method for sending messages

    static void sendMessages() {

        System.out.print("\nHow many messages do you wish to send: ");
        //prompt for the user to input the number of messages to be sent
        int total = input.nextInt();
        input.nextLine();
        
        //for loop for the total number of messages
        for (int i = 1; i <= total; i++) {

            System.out.println("\n--- Message " + i + " ---");

            // RECIPIENT
            System.out.print("Enter recipient number: ");
            String recipientNum = input.nextLine();
            
            //if statement to check if the cellphone number matches the conditions
            if (!recipientNum.matches("^\\+27\\d{9}$")) {

                System.out.println("Cellphone number incorrectly formatted.");
                continue;
            }

            //Prompt for the user to enter a message they wish to send
            System.out.print("Enter message: ");
            String textMessage = input.nextLine();
            
            //if statement to check the lenght of the message 
            if (textMessage.length() > 250) {

                System.out.println("Message exceeds 250 characters.");
                continue;
            }

            numMessagesSent++;
            
            //method to generate ID for the message
            String messageID = generateID();

            String messageHash = generateHash(messageID, textMessage);

            // Numeric menu for the user to select an option
            System.out.println("\n(1) Send Message");
            System.out.println("(2) Delete Message");
            System.out.println("(3) Store Message");
            
            //prompt for the user to input their choice
            System.out.print("Choose: ");
            String action = input.nextLine();
            
             
            //if statement for the menu options
            if (action.equals("1")) {

                System.out.println("\nMessage successfully sent");

                System.out.println("Message ID: " + messageID);
                System.out.println("Recipient: " + recipientNum);
                System.out.println("Message: " + textMessage);
                System.out.println("Message Hash: " + messageHash);

                saveMessage(messageID, recipientNum,
                        textMessage, messageHash);

            } else if (action.equals("2")) {

                numMessagesSent--;

                System.out.println("Message deleted.");

            } else if (action.equals("3")) {

                saveMessage(messageID, recipientNum,
                        textMessage, messageHash);

                System.out.println("Message stored.");

            } else {

                numMessagesSent--;

                System.out.println("Invalid option.");
            }
        }

        System.out.println("\nTotal messages sent: "
                + numMessagesSent);
    }

  
    // Method for generating the messageID

    static String generateID() {

        Random random = new Random();

        String id = "";

        for (int i = 0; i < 10; i++) {

            id += random.nextInt(10);
        }

        return id;
    }

  
    // method for generating the message hash

    static String generateHash(String id, String message) {

        String first2 = id.substring(0, 2);

        String[] words = message.split(" ");

        String firstWord = words[0].toUpperCase();

        String lastWord = words[words.length - 1].toUpperCase();

        return first2 + ":" + numMessagesSent + ":"
                + firstWord + lastWord;
    }


    // Json method for saving messages

    static void saveMessage(String id,
            String recipient,
            String message,
            String hash) {
 
        try {

            FileWriter file = new FileWriter(
                    "messages.json", true);

            file.write("{\n");
            file.write("\"MessageID\":\"" + id + "\",\n");
            file.write("\"Recipient\":\"" + recipient + "\",\n");
            file.write("\"Message\":\"" + message + "\",\n");
            file.write("\"Hash\":\"" + hash + "\"\n");
            file.write("}\n\n");

            file.close();

        } catch (IOException e) {

            System.out.println("Error saving message.");
        }
    }
}   
