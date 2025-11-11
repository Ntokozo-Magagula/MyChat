package RCmychat;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit test class for the Message class.
 * 
 * @author Ntokozo Magagula
 */
public class MessageTest {

    // Create one instance of Message for all tests
    private final Message instance = new Message();

    @Test
    public void testCheckRecipientCell() {
        
        String validRecipient = "+27831234567";  
        String invalidRecipient = "0831234567";  

        // Test valid case
        boolean resultValid = instance.checkRecipientCell(validRecipient);
        assertTrue(resultValid, "Expected TRUE for valid international number format.");

        // Test invalid case
        boolean resultInvalid = instance.checkRecipientCell(invalidRecipient);
        assertFalse(resultInvalid, "Expected FALSE for invalid number (missing +27).");
    }

    @Test
    public void testCheckMessageLength() {
        String validMessage = "This is a short message.";
        String longMessage = "a".repeat(260); 

        // Test valid message
        String resultValid = instance.checkMessageLength(validMessage);
        assertEquals("Message ready to send.", resultValid);

        // Test long message
        String resultLong = instance.checkMessageLength(longMessage);
        assertTrue(resultLong.contains("Message exceeds 250 characters"),
                "Expected warning for long messages.");
    }

    /**
     * Test: generateMessageID
     * User can observe generated ID output
     */
    @Test
    public void testGenerateMessageID() {
        String generatedID = instance.generateMessageID();
        System.out.println("Generated Message ID: " + generatedID);
        assertNotNull(generatedID, "Message ID should not be null.");
        assertFalse(generatedID.isEmpty(), "Message ID should not be empty.");
    }

    /**
     * Test: createMessageHash
     * 
     */
    @Test
    public void testCreateMessageHash() {
        String messageID = "MSG001";
        String messageText = "Hello World!";
        int count = 1;

        String hash = instance.createMessageHash(messageID, messageText, count);
        System.out.println("Generated Hash: " + hash);

        assertNotNull(hash, "Hash should not be null.");
        assertFalse(hash.isEmpty(), "Hash should not be empty.");
    }

    /**
     *Test: displaySentMessages
     * Checks that method runs safely (no crash)
     */
    @Test
    public void testDisplaySentMessages() {
        String senderName = "John";
        assertDoesNotThrow(() -> instance.displaySentMessages(senderName),
                "DisplaySentMessages should not throw an error.");
    }

    /**
     *Test: displayMessageReport
     * Just checks that report can be shown without crashing
     */
    @Test
    public void testDisplayMessageReport() {
        assertDoesNotThrow(() -> instance.displayMessageReport(),
                "DisplayMessageReport should not throw an error.");
    }
}
