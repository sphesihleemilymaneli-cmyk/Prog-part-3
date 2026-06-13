/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.progpart1;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Message {

    static boolean searchByMessageIDs(String searchID, ArrayList<Message> allMessages) {
        for (Message msg : allMessages) {
            if (msg.getMessageID().equals (searchID)) {
                System.out.println("Message ID: " + msg.getMessageID());
                System.out.println("Message Hash: " + msg.getMessageHash());
                System.out.println("Message Recipient: " + msg.getRecipient());
                System.out.println("Message: " + msg.getMessageText());
                return true;
            }
        }
    System.out.println("Message ID not found.");
    return false;
    }
    
    //Variables
    private String messageID;
    private int messageNumber;
    private String recipient;
    private String messageText;
    private String messageHash;

    // Tracking variables 
    public static ArrayList<String> sentMessages = new ArrayList<>();
    public static ArrayList<String> disregardMessages = new ArrayList<>();
    public static ArrayList<String> storedMessages = new ArrayList<>();
    public static ArrayList<String> messageHashes = new ArrayList<>();
    public static ArrayList<String> messageIDs = new ArrayList<>();
    private static int totalMessagesSent = 0;
    

    // Constructor
    public Message(int messageNumber, String recipient, String messageText) {
        this.messageNumber = messageNumber;
        this.recipient = recipient;
        this.messageText = messageText;
        
        // Call helper methods to assign IDs and hashes automatically
        this.messageID = generateMessageID();
        this.messageHash = createMessageHash();
    }

    // Helper method to make a random 10 digit ID
    private String generateMessageID() {
        Random rand = new Random();
       
        long min = 1000000000L;
        long max = 9999999999L;
        long id = min + (long)(rand.nextDouble() * (max - min));
        return String.valueOf(id);
    }

    //Check ID
    public boolean checkMessageID() {
        if (messageID.length() <= 10) {
            return true;
        } else {
            return false;
        }
    }

    //Validate
    public String checkRecipientCell() {
       
        if (recipient.length() <= 10 && recipient.startsWith("+")) {
            return "Cell phone number successfully captured.";
        } 
        
        return "Cellphone number is incorrectly formatted or does not contain an international code. " 
             + "Please correct the number and try again.";
    }

    //Builds the tracking hash string
    public String createMessageHash() {
        String idPart = messageID.substring(0, 2);
        
        String[] words = messageText.trim().split(" ");
        String firstWord = words[0];
        String lastWord = words[words.length - 1];
        
        // Clean up punctuation 
        String cleanLastWord = "";
        for (int i = 0; i < lastWord.length(); i++) {
            char ch = lastWord.charAt(i);
            if (Character.isLetterOrDigit(ch)) {
                cleanLastWord += ch;
            }
        }
        
        this.messageHash = (idPart + ":" + messageNumber + ":" + firstWord + cleanLastWord).toUpperCase();
        return this.messageHash;
    }

    // Ask the user what to do with the message
    public String SentMessage(Scanner input) {
        System.out.println("\nWhat would you like to do with this message?");
        System.out.println("1) Send Message");
        System.out.println("2) Disregard Message");
        System.out.println("3) Store Message to send later");
        System.out.print("Choose an option: ");
        
        String choice = input.nextLine().trim();
    
        if (choice.equals("1")) {
            int totalMessagesSent = 0;
            totalMessagesSent++;
            sentMessages.add(messageText);
            messageHashes.add(messageHash);
            messageIDs.add(messageID);
            return "Message successfully sent.";
        } else if (choice.equals("2")) {
            return "Press 0 to delete the message.";
        } else if (choice.equals("3")) {
            storedMessages.add(messageText);
            messageHashes.add(messageHash);
            messageIDs.add(messageID);
            return "Message successfully stored.";
        } else {
            return "Invalid option selected.";
        }
    }

   
    public String printMessageDetails() {
        String details = "Message ID: " + messageID +
                         " | Message Hash: " + messageHash +
                         " | Recipient: " + recipient +
                         " | Message: " + messageText;
        return details;
    }

    //Print message history
    public static String printMessages() {
        if (sentMessages.isEmpty()) {
            return "No messages sent yet.";
        }
        
        
        String output = "=== Sent Messages ===\n";
        for (int i = 0; i < sentMessages.size(); i++) {
            output += sentMessages.get(i) + "\n";
        }
        return output;
    }

    // Counter for tracking total messages sent
    public static int returnTotalMessages() {
        int totalMessagesSent = 0;
        return totalMessagesSent;
    }

    
    public String getMessageID() { 
        return this.messageID; 
    }
    
    public String getMessageHash() { 
        return this.messageHash; 
    }
    
    public String getRecipient() { 
        return this.recipient; 
    }
    
    public String getMessageText() { 
        return this.messageText; 
    }
    
    public int getMessageNumber() { 
        return this.messageNumber; 
    }
//Return the longest message across sent and stored
    public static String getLongestMessage(){
        ArrayList<String> all = new ArrayList<>();
        all.addAll(sentMessages);
        all.addAll(storedMessages);
        if (all.isEmpty()) return "No messages available;";
        String longest = "";
        boolean found = false;
        for (String m : all) {
           
        if (m.length()> longest.length()) longest = m;
    }
        return longest;
    }
//search by messageID
    public static String searchByMessageID(String id, ArrayList<Message> allMessages) {
        for (Message m : allMessages) {
            return "Recipient: " + m.recipient + "Message: " + m.messageText;
        }
    
    return "Message ID not found.";
    }
//search all messages for a particular recipient
    public static ArrayList<String> searchByRecipient(String cell, ArrayList<Message> allMessages) {
        ArrayList<String> results = new ArrayList<>();
        for (Message m: allMessages) {
            if (m.recipient.equals(cell)){
            results.add(m.messageText);
        }
    }
    return results;
    }
//Delete a message using its hash
            public static String deleteByHash(String hash,ArrayList<Message> allMessages) {
                for (Message m : allMessages) {
                    if (m.messageHash.equals(hash)) {
                        String deleted = m.messageText;
                        sentMessages.remove(deleted);
                        storedMessages.remove(deleted);
                        messageHashes.remove(hash);
                        messageIDs.remove(m.messageID);
                        allMessages.remove(m);
                        return "Message:\"" + deleted + "\"successfully deleted.";
                   }
                   
            }
          return "Hash not found.";
            }     
//Display full report
public static String displayReport(ArrayList<Message> allMessages) {
    StringBuilder sb = new StringBuilder ("===Message Report===\n");
    for (Message m : allMessages) {
        if (sentMessages.contains(m.messageText)|| storedMessages.contains(m.messageText)) {
            sb.append("Hash     : ").append(m.messageHash).append("\n");
            sb.append("Recipient: ").append(m.recipient).append("\n");
            sb.append("Message  : ").append(m.messageText).append("\n");
            sb.append("-----------\n");
        }
    }
    return sb.toString();
}

}