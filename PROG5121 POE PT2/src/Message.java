import java.io.*;
import java.util.*;

public class Message {
    private String messageID;
    private int messageNumber;
    private String recipient;
    private String messageText;
    private String messageHash;

    public Message(String messageID, int messageNumber, String recipient, String messageText, String messageHash) {
        this.messageID = messageID;
        this.messageNumber = messageNumber;
        this.recipient = recipient;
        this.messageText = messageText;
        this.messageHash = messageHash;
    }

    public boolean checkMessageID() {
        return messageID != null && messageID.matches("\\d{10}");
    }

    public String checkRecipientCell() {
        Login validator = new Login();
        if (validator.checkCellPhoneNumber(recipient))
            return "Cell phone number successfully captured.";
        else
            return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
    }

    public String createMessageHash() {
        return messageHash;
    }

    public String sentMessage(int choice) {
        switch (choice) {
            case 1: return "Message successfully sent.";
            case 2: return "Press 0 to delete the message.";
            case 3: return "Message successfully stored.";
            default: return "Invalid action.";
        }
    }

    public static String printMessages(List<Message> messages) {
        if (messages.isEmpty()) return "No messages in this session.";
        StringBuilder sb = new StringBuilder();
        for (Message m : messages) {
            sb.append("ID: ").append(m.messageID)
              .append(" | Hash: ").append(m.messageHash)
              .append(" | Recipient: ").append(m.recipient)
              .append(" | Message: ").append(m.messageText)
              .append("\n");
        }
        return sb.toString();
    }

    public void storeMessageToJson() {
        String json = "{"
            + "\"messageID\":\"" + messageID + "\","
            + "\"messageNumber\":" + messageNumber + ","
            + "\"recipient\":\"" + escapeJson(recipient) + "\","
            + "\"message\":\"" + escapeJson(messageText) + "\","
            + "\"messageHash\":\"" + messageHash + "\","
            + "\"timestamp\":\"" + new Date() + "\""
            + "}";
        try (FileWriter fw = new FileWriter("messages.json", true);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {
            out.println(json);
        } catch (IOException e) {
            System.out.println("Error storing message: " + e.getMessage());
        }
    }

    private String escapeJson(String s) {
        return s.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    public void printMessageDetails() {
        System.out.println("\n--- Message Details ---");
        System.out.println("Message ID: " + messageID);
        System.out.println("Message Hash: " + messageHash);
        System.out.println("Recipient: " + recipient);
        System.out.println("Message: " + messageText);
        System.out.println("------------------------");
    }

    // Getters for testing
    public String getMessageID() { return messageID; }
    public String getMessageHash() { return messageHash; }
    public String getRecipient() { return recipient; }
    public String getMessageText() { return messageText; }
}
