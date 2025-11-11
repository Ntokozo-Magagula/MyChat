package RCmychat;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.JOptionPane;
/**
 *
 * @author Ntokozo Magagula
 */
class Message {
     int totalMessages = 0;
    Random random = new Random();

    // ArrayLists to store information
    ArrayList<String> sentMessages = new ArrayList<>();
    ArrayList<String> disregardedMessages = new ArrayList<>();
    ArrayList<String> storedMessages = new ArrayList<>();
    ArrayList<String> messageHashes = new ArrayList<>();
    ArrayList<String> messageIDs = new ArrayList<>();
    ArrayList<String> recipients = new ArrayList<>();

    // Check recipient phone number
    boolean checkRecipientCell(String recipient) {
        return recipient.startsWith("+27") && recipient.length() <= 13;
    }

    // Send messages
    public void sendMessages() {
        int numMessages = Integer.parseInt(JOptionPane.showInputDialog("Enter number of messages to send:"));

        for (int i = 0; i < numMessages; i++) {
            String recipient = JOptionPane.showInputDialog("Enter recipient number (must start with +27):");
            if (!checkRecipientCell(recipient)) {
                JOptionPane.showMessageDialog(null, "Invalid cellphone number, try again.");
                continue;
            }

            String message = JOptionPane.showInputDialog("Enter your message (max 250 characters):");
            String check = checkMessageLength(message);
            JOptionPane.showMessageDialog(null, check);

            if (check.startsWith("Message exceeds")) {
                disregardedMessages.add(message);
                continue;
            }

            String messageID = generateMessageID();
            String messageHash = createMessageHash(messageID, message, i + 1);

            String[] options = {"Send Message", "Ignore Message"};
            int choice = JOptionPane.showOptionDialog(null, "Choose an action:", "Message Options",
                    JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, options, options[0]);

            if (choice == 0) { // Send
                sentMessages.add(message);
                messageIDs.add(messageID);
                messageHashes.add(messageHash);
                recipients.add(recipient);
                totalMessages++;
                JOptionPane.showMessageDialog(null, "Message sent successfully!");
            } else if (choice == 1) { // Ignore
                disregardedMessages.add(message);
                JOptionPane.showMessageDialog(null, "Message disregarded.");
            }
        }

        JOptionPane.showMessageDialog(null, "Total messages sent: " + totalMessages);
    }

    // Generate random message ID
    public String generateMessageID() {
        long id = 1000000000L + random.nextInt(900000000);
        return String.valueOf(id);
    }

    // Check message length
    public String checkMessageLength(String message) {
        if (message.length() > 250) {
            int over = message.length() - 250;
            return "Message exceeds 250 characters by " + over + ", please shorten it.";
        }
        return "Message ready to send.";
    }

    // Create message hash
    public String createMessageHash(String messageID, String message, int count) {
        String a = message.substring(0, 1);
        String b = message.substring(1, 2);
        String c = message.split(" ")[0];
        String d = message.split(" ")[message.split(" ").length - 1];
        return a + b + "," + count + "," + c.toUpperCase() + d.toUpperCase();
    }

    // Display all sent messages
    public void displaySentMessages(String senderName) {
        if (sentMessages.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No messages sent yet.");
            return;
        }

        String output = "--- Sent Messages ---\n";
        for (int i = 0; i < sentMessages.size(); i++) {
            output += "Sender: " + senderName +
                      "\nRecipient: " + recipients.get(i) +
                      "\nMessage: " + sentMessages.get(i) + "\n\n";
        }
        JOptionPane.showMessageDialog(null, output);
    }

    // Display longest sent message
    public void displayLongestMessage() {
        if (sentMessages.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No messages available.");
            return;
        }

        String longest = sentMessages.get(0);
        for (int i = 1; i < sentMessages.size(); i++) {
            if (sentMessages.get(i).length() > longest.length()) {
                longest = sentMessages.get(i);
            }
        }

        JOptionPane.showMessageDialog(null, "Longest Sent Message:\n" + longest);
    }

    // Search message by ID
    public void searchByMessageID() {
        String id = JOptionPane.showInputDialog("Enter message ID to search:");
        boolean found = false;

        for (int i = 0; i < messageIDs.size(); i++) {
            if (messageIDs.get(i).equals(id)) {
                JOptionPane.showMessageDialog(null, "Recipient: " + recipients.get(i) +
                        "\nMessage: " + sentMessages.get(i));
                found = true;
                break;
            }
        }

        if (!found) {
            JOptionPane.showMessageDialog(null, "Message ID not found.");
        }
    }

    // Search messages by recipient
    public void searchByRecipient() {
        String recipient = JOptionPane.showInputDialog("Enter recipient number to search:");
        String results = "Messages sent to " + recipient + ":\n";
        boolean found = false;

        for (int i = 0; i < recipients.size(); i++) {
            if (recipients.get(i).equals(recipient)) {
                results += sentMessages.get(i) + "\n";
                found = true;
            }
        }

        if (found) {
            JOptionPane.showMessageDialog(null, results);
        } else {
            JOptionPane.showMessageDialog(null, "No messages found for that recipient.");
        }
    }

    // Delete message using hash
    public void deleteByHash() {
        String hash = JOptionPane.showInputDialog("Enter message hash to delete:");
        boolean found = false;

        for (int i = 0; i < messageHashes.size(); i++) {
            if (messageHashes.get(i).equals(hash)) {
                sentMessages.remove(i);
                messageHashes.remove(i);
                recipients.remove(i);
                messageIDs.remove(i);
                JOptionPane.showMessageDialog(null, "Message deleted successfully.");
                found = true;
                break;
            }
        }

        if (!found) {
            JOptionPane.showMessageDialog(null, "Message hash not found.");
        }
    }

    // Display full report
    public void displayMessageReport() {
        if (sentMessages.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No sent messages to display.");
            return;
        }

        String report = "--- Message Report ---\n";
        for (int i = 0; i < sentMessages.size(); i++) {
            report += "Message ID: " + messageIDs.get(i) +
                      "\nMessage Hash: " + messageHashes.get(i) +
                      "\nRecipient: " + recipients.get(i) +
                      "\nMessage: " + sentMessages.get(i) +
                      "\n-------------------\n";
        }
        JOptionPane.showMessageDialog(null, report);
    }
}
