/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */

    
    package whatsapp;
    
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * @author kamva
 */
public class MessageTest {
    //Reference :ChatGPT(2025)
    //USED TO REST TOTAL MESSGAES COUNTER BEFORE EACH TEST IS RUN 
    @BeforeEach
public void setup(){
    Message.totalMessages=0;
}
    
    
    // Test checkValidMessageLength method
    @Test
    public void testCheckValidMessageLength() {
        // Test with message exactly at 250 characters
       String validMessage="This is a valid message under 250 etters ";
       String result =Message.checkValidMessageLength(validMessage);
       assertEquals("Message is ready to send",result);
    }
    
    @Test
    public void testCheckInValidMessageLength() { 
        String oversize ="Hello world".repeat(270);
        String result =Message.checkValidMessageLength(oversize);
        int excess =oversize.length()-250;
        String expected ="Message exceeds 250 letters by ("+excess+") ,reduce the size ";
        assertEquals(expected,result);
    }
    
     @Test
    public void testCheckValidRecipientCellNUmber() {
        String ValidCellNum="+27123456789";
        String result=Message.checkRecipirntCellNumber(ValidCellNum);
        assertEquals("Cell Phone number sucessfully added ",result );
    }
    
     @Test
    public void textCheckInvalidRecipientCellNumber() {
        String InvalidCellNum="123456";
        String result =Message.checkRecipirntCellNumber(InvalidCellNum);
        assertEquals("Cell phone number is incorrectly formateed or does not contain a country code ",result);
        
    }
    
     @Test
    public void testCheckNumberOfSentMessagesValid() {
        String validInput = "5";
        boolean result =Message.checkNumberOfsentMessages(validInput);
        assertTrue(result);
    }
    
    
     @Test
    public void testCheckNumberofsentMessagesInvalid() {
        String Invalid ="ABY";
        boolean result =Message.checkNumberOfsentMessages(Invalid);
        assertFalse(result);
    }
     @Test
    public void testCheckValidMesssageID() {
        String validInput="MSG123456789";
        boolean result =Message.checkMessage(validInput);
        assertTrue(result);
    }
    
     @Test
    public void testCheckInvalidMessageID() {
        String invalidInput ="MSG123";
        boolean result =Message.checkMessage(invalidInput);
        assertFalse(result);
    }
    
    
    
     @Test
    public void testCreateMessageHash() {
        String MessageID="MSG123";
        String message ="Hello World Test Mssage";
        int messageNumber =1;
        
        String result =Message.createMessageHash(MessageID, message, messageNumber);
        assertTrue(result.contains("MS"));
          assertTrue(result.contains("1"));
            assertTrue(result.contains("Hello"));
              assertTrue(result.contains("Message"));
       
    }
      @Test
    public void testReturnTotalMessage() {
        assertEquals(0,Message.returnTotalMessages());
        Message.totalMessages=5;
        assertEquals(5,Message.returnTotalMessages());
        
    }
      @Test
    public void testPrintMessage() {
        Message.totalMessages =3 ;
       String result=Message.printMessages();
       assertEquals("Total Messages :" + 3 ,result); 
    }
      @Test
    public void testCreateMessageHashGiven() {
        String messageID ="HITONIGHT";
        String message ="When suppiles with data from test case";
        int messageNumber =0;
        String result =Message.createMessageHash(messageID, message, messageNumber);
        assertTrue(result.startsWith("HI"));
         assertTrue(result.startsWith(":0:"));
          assertTrue(result.startsWith("WHEN"));
           assertTrue(result.startsWith("CASE"));
        
    }
}