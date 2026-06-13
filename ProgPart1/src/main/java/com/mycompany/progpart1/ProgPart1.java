/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.progpart1;
        
import java.util.ArrayList;
import java.util.Scanner;

public class ProgPart1 {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Login user = new Login();

        String firstname, username, password, cellphone, message;

        // ===== REGISTRATION LOOP =====
        do {
            System.out.println("\n=== Registration ===");

            System.out.print("Enter firstname: ");
            firstname = input.nextLine();

            System.out.print("Enter lastname: ");
            String lastname = input.nextLine();

            System.out.print("Enter username: ");
            username = input.nextLine();

            System.out.print("Enter password: ");
            password = input.nextLine();

            System.out.print("Enter cellphone number (+27...): ");
            cellphone = input.nextLine();

            message = user.registerUser(firstname, username, password, cellphone);
            System.out.println(message);

        } while (!message.equals("User successfully registered."));

        // ===== LOGIN WITH LIMIT =====
        int attempts = 0;
        boolean status = false;

        while (attempts < 3 && !status) {
            System.out.println("\n=== Login ===");

            System.out.print("Enter username: ");
            String loginUser = input.nextLine();

            System.out.print("Enter password: ");
            String loginPass = input.nextLine();

            status = user.loginUser(loginUser, loginPass);
            System.out.println(user.returnLoginStatus(status));

            attempts++;

            if (!status && attempts < 3) {
                System.out.println("Attempts left: " + (3 - attempts));
            }
        }

        if (!status) {
            System.out.println("Too many failed attempts. Account locked.");
            input.close();
            return;
        }

        // ===== QUICKCHAT =====
        System.out.println("\nWelcome to QuickChat.");

        int numMessages = 0;
        while (numMessages <= 0) {
            System.out.print("How many messages do you wish to send? ");
            try {
                numMessages = Integer.parseInt(input.nextLine().trim());
                if (numMessages <= 0) System.out.println("Please enter a number greater than 0.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a whole number.");
            }
        }

        int messageCounter = 0;
        ArrayList<Message> allMessages = new ArrayList<>();
        boolean running = true;

        while (running) {
            System.out.println("\n--- QuickChat Menu ---");
            System.out.println("1) Send Messages");
            System.out.println("2) Show recently sent messages");
            System.out.println("3) Stored Messages");
            System.out.println("4) Quit");
            System.out.print("Choose an option: ");
            String choice = input.nextLine().trim();

            switch (choice) {

                case "1":
                    messageCounter = 0;
                    for (int i = 0; i < numMessages; i++) {
                        messageCounter++;
                        System.out.println("\n--- Message " + messageCounter + " of " + numMessages + " ---");

                        System.out.print("Enter recipient cell number (+international code, max 10 chars): ");
                        String recipient = input.nextLine().trim();

                        String msgText = "";
                        boolean validMessage = false;
                        while (!validMessage) {
                            System.out.print("Enter message (max 250 characters): ");
                            msgText = input.nextLine();
                            if (msgText.length() > 250) {
                                int over = msgText.length() - 250;
                                System.out.println("Message exceeds 250 characters by " + over + "; please reduce the size.");
                            } else {
                                validMessage = true;
                            }
                        }

                        Message msg = new Message(messageCounter, recipient, msgText);
                        System.out.println(msg.checkRecipientCell());
                        System.out.println("Message ID generated: " + msg.getMessageID());
                        System.out.println("Message Hash: " + msg.getMessageHash());

                        String result = msg.SentMessage(input);
                        allMessages.add(msg);
                        System.out.println(result);

                        if (result.equals("Message successfully sent.")) {
                            System.out.println("\n" + msg.printMessageDetails());
                        }
                    }
                    System.out.println("\nTotal messages sent: " + Message.returnTotalMessages());
                    break;

                case "2":
                    System.out.println(Message.printMessages());
                    break;

                case "3":
                    System.out.println("\n--- Stored Messages Menu ---");
                    System.out.println("a) Display sender and recipient of all stored messages");
                    System.out.println("b) Display longest message");
                    System.out.println("c) Search by message ID");
                    System.out.println("d) Search by recipient");
                    System.out.println("e) Delete message by hash");
                    System.out.println("f) Display full report");
                    System.out.print("Choose an option: ");
                    String subChoice = input.nextLine().trim().toLowerCase();

                    switch (subChoice) {
                        case "a":
                            if (Message.storedMessages.isEmpty()) {
                                System.out.println("No stored messages.");
                            } else {
                                for (Message m : allMessages) {
                                    if (Message.storedMessages.contains(m.getMessageText())) {
                                        System.out.println("Sender: You | Recipient: " + m.getRecipient());
                                    }
                                }
                            }
                            break;

                        case "b":
                            System.out.println("Longest: " + Message.getLongestMessage());
                            break;

                        case "c":
                            System.out.print("Enter message ID: ");
                            String searchID = input.nextLine().trim();
                            System.out.println(Message.searchByMessageIDs(searchID, allMessages));
                            break;

                        case "d":
                            System.out.print("Enter recipient number: ");
                            String searchCell = input.nextLine().trim();
                            ArrayList<String> found = Message.searchByRecipient(searchCell, allMessages);
                            if (found.isEmpty()) {
                                System.out.println("No messages found for that recipient.");
                            } else {
                                for (String msg2 : found) {
                                    System.out.println(msg2);
                                }
                            }
                            break;

                        case "e":
                            System.out.print("Enter message hash to delete: ");
                            String hash = input.nextLine().trim();
                            System.out.println(Message.deleteByHash(hash, allMessages));
                            break;

                        case "f":
                            System.out.println(Message.displayReport(allMessages));
                            break;

                        default:
                            System.out.println("Invalid option.");
                    }
                    break;

                case "4":
                    running = false;
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option. Please choose 1, 2, 3, or 4.");
            }
        }

        System.out.println("\nTotal messages sent this session: " + Message.returnTotalMessages());
    }
}