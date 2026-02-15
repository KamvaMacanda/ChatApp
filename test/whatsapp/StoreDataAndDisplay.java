/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package whatsapp;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*; 

/**
 *
 * @author kamva
 */
public class StoreDataAndDisplay {
    
    private sendingTexts messagingSystem;
    private Message testMessage1;
    private Message testMessage2;    
    private Message testMessage3;
    private Message testMessage4;
    
    @BeforeEach 
    public void setup(){
        messagingSystem = new sendingTexts();
        //test data setup
        testMessage1 = new Message("MSG123456", "Did you get the cake?", "+2783388467", "MS:1:DIDCAKE?");
        testMessage2 = new Message("MSG789012", "It is dinner time!", "+27833884567", "MS:2:ITTIME!");
        testMessage3 = new Message("MSG3457678", "Ok, I am leaving without you.", "+27833884567", "MS:3:OKYOU.");
        testMessage4 = new Message("MSG456789", "Where are you? You are late! I have asked you to be on time", "+27833884567", "MS:4:WhereTime");
        
    }
    
    @Test 
    public void testSentMessageArrayPopulated(){
        //storing test messages
        messagingSystem.storeMessage(testMessage1);
        messagingSystem.storeMessage(testMessage2);
        messagingSystem.storeMessage(testMessage3);
        messagingSystem.storeMessage(testMessage4);
        
        //making sure that the messages are saved with ChatGPT assistance(2025)
        assertEquals(4, messagingSystem.storedMessages.size(), "Must have 4 stored messages");
        assertEquals("Did you get the cake?", messagingSystem.storedMessages.get(0).getContent());
        assertEquals("It is dinner time!", messagingSystem.storedMessages.get(1).getContent());
         
    }
    
    @Test 
    public void testDisplayLongestMessage(){
        //displaying the longest message
        messagingSystem.storeMessage(testMessage1);
        messagingSystem.storeMessage(testMessage2);
        messagingSystem.storeMessage(testMessage3);
        messagingSystem.storeMessage(testMessage4);
        
        String longestContent = "";
        for (Message msg : messagingSystem.storedMessages){
            if(msg.getContent().length() > longestContent.length()){
                longestContent = msg.getContent();
            }
        }
        
        assertEquals("Where are you? You are late! I have asked you to be on time", longestContent);
        assertEquals(67, longestContent.length(), "Longest message should be 67 characters");
    }
    
    @Test
    public void testSearchForMessageID() {
        messagingSystem.storeMessage(testMessage4);
        
        // Search for message by ID
        Message foundMessage = null;
        for (Message msg : messagingSystem.storedMessages) {
            if (msg.getMessageId().equals("MSG456789")) {
                foundMessage = msg;
                break;
            }
        }
        assertNotNull(foundMessage, "Message should be found");
        assertEquals("MSG45  46789", foundMessage.getMessageId());
        assertEquals("+27833884567", foundMessage.getReceipt());
    }
    
    @Test
    public void testSearchMessagesByRecipient() {
        messagingSystem.storeMessage(testMessage1);
        messagingSystem.storeMessage(testMessage2);
        messagingSystem.storeMessage(testMessage3);
        
        // Search for messages sent to specific recipient
        String searchRecipient = "+27833884567";
        int messageCount = 0;
        
        for (Message msg : messagingSystem.storedMessages) {
            if (msg.getReceipt().equals(searchRecipient)) {
                messageCount++;
            }
        }
        
        assertEquals(2, messageCount, "Should find 2 messages for recipient");
        
        //Checking if the correct  messages are found to search for with the assistance of chat GPT(2025)
        boolean foundMessage2 = false;
        boolean foundMessage3 = false;
        
        for (Message msg : messagingSystem.storedMessages) {
            if (msg.getReceipt().equals(searchRecipient)) {
                if (msg.getContent().equals("It is dinner time!")) {
                    foundMessage2 = true;
                }
                if (msg.getContent().equals("Ok, I am leaving without you.")) {
                    foundMessage3 = true;
                }
            }
        }
        
        assertTrue(foundMessage2, "Should find 'It is dinner time!' message");
        assertTrue(foundMessage3, "Should find 'Ok, I am leaving without you.' message");
    }
    
    //  Delete message using message hash with the assiatance of ChatGPT(2025)
    @Test
    public void testDeleteMessageByHash() {
        messagingSystem.storeMessage(testMessage2);
        messagingSystem.storeMessage(testMessage3);
        
        assertEquals(2, messagingSystem.storedMessages.size(), "Should start with 2 messages");
        
        // Remove message by hash
        String hashToDelete = "MS:3:OKYOU.";
        messagingSystem.storedMessages.removeIf(msg -> msg.getHash().equals(hashToDelete));
        
        assertEquals(1, messagingSystem.storedMessages.size(), "Should have 1 message after deleting");
        
        // checking that the correct message was deleted
        boolean messageDeleted = true;
        for (Message msg : messagingSystem.storedMessages) {
            if (msg.getHash().equals(hashToDelete)) {
                messageDeleted = false;
                break;
            }
        }
        
        assertTrue(messageDeleted, "Message with hash 'MS:3:OKYOU.' should be deleted");
    }
    
    // Display a full report of all messages sent or stored information is correct and 
    @Test
    public void testDisplayReport() {
        messagingSystem.storeMessage(testMessage1);
        messagingSystem.storeMessage(testMessage2);
        messagingSystem.storeMessage(testMessage3);
        
        // Verify report data is complete
        assertEquals(3, messagingSystem.storedMessages.size(), "Report should show 3 messages");
        
        // Check that all required fields are present for each message
        for (Message msg : messagingSystem.storedMessages) {
           
            assertNotNull(msg.getReceipt(), "Recipient should not be null");
            assertNotNull(msg.getContent(), "Message content should not be null");
            assertTrue(msg.getContent().length() > 0, "Message should have content");
        }
        
        // Verify specific message details
        Message firstMsg = messagingSystem.storedMessages.get(0);
        assertEquals("MSG123456", firstMsg.getMessageId());
        assertEquals("MS:1:DIDCAKE?", firstMsg.getHash());
        assertEquals("+2783388467", firstMsg.getReceipt());
        assertEquals("Did you get the cake?", firstMsg.getContent());
    }
    
}

 