/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author kamva
 */

package whatsapp;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.util.Scanner;
import javax.swing.*;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

public class sendingTexts {
   
    String message;
    String input ;
    String cellNum;
    
    //constants 
      //Used ChatGPT fro the assistance of Arraylist creating and Json implementation//
     public static final int MAX_MESSAGES = 20;
      public static final String JSON_FILE ="message.json";
     public final List<Message>storedMessages=new ArrayList<>();
     public static final Gson gson =new GsonBuilder().setPrettyPrinting().create();
     
    
     ///Reference : ChatGPT(2025)
     ///used ChatGPT i the assiatnce of creating and storing messages in a JSON FILE
     ///  for the assitance of creating message count //
     
     ///Message Storage using Arrays //
     private final String[] receipts = new String[MAX_MESSAGES]; 
     private final String[] messages = new String[MAX_MESSAGES];
     private final String[] messageIds  =new String[MAX_MESSAGES];
     private final String[]messageHash=new String[MAX_MESSAGES];
     //array for message hash and delteting message //
     private final String[]disregardedMessage=new String [MAX_MESSAGES];
     
     
     //adding counter for each array/
  private int sentCount = 0;
private int disregardedCount = 0;
private int storedCount = 0;
private int totalMessageCount = 0;
    private  int messageCount = 0 ;  
     
     
     //variables for messagges infomration //
    
   
     private Scanner scanner =new Scanner (System.in); 
     private List<Message> messageDatabase = new ArrayList();
    
    
     public  void storeMessage( Message message){
         storedMessages.add(message);
         
         saveMessagesJsonToFile();
     }
    
    
     public void startingChat(){
         loadMessageFromFile();
          int choice =0;
          
         while (choice!=3){
         String menu="----Quick chat options ------\n"+
                    "1. Send Message\n"+
                    "2. View Message\n"+
                     "3.Display Sender And Receipt\n"+
                     "4.Display longest message\n"+
                     "5. search Message by ID\n"+
                     "6.Search Message bby Recipient\n "+
                     "7. Delete Message by Hash\n"+
                     "8. Display Full Message Report\n"+
                     "9.Quit\n"+
                     "Choose an option :";
             String input =JOptionPane.showInputDialog(null,menu,"Quick Chat",
                     JOptionPane.QUESTION_MESSAGE);    
        if (input==null){
            break;//added a exit if the user puts nothing
        }
         try{
             
             choice=Integer.parseInt(input);
         
         //Chossing the choce//
         switch(choice){
           case 1 : 
           sendMessage();
             break ;
         
             case 2: 
             viewMessages();
             break ;
              
             case 3 :
                 displaySenderAndReceipt();
                 break;
                 
             case 4: 
                 displayLongestMessage();
                 break;
                 
             case 5:
                 searchMessagebyID();
                 break;
             case 6 :
                 seacrhMessageByRecipient();
                 break;
                 
             case 7:
                 deleteMessagehash();
                 break;
             case 8 :
                 displayFullMessageReport();
                 break;
             case 9: 
                JOptionPane.showMessageDialog(null," You quit !");
                JOptionPane.showMessageDialog(null," Total Messages sent  :\n " 
                        + Message.returnTotalMessages());
               return ;
                              
             default: 
             JOptionPane.showMessageDialog(null," Invalid choice !");
             
                }
                } catch (NumberFormatException e){
                       JOptionPane.showMessageDialog(null,"Enter a valid number !");
                                 
               }
            }
        }
        
        //send message method//
      //entering number of messaged desired to send//
           public void sendMessage() {
             
                   String countInput =JOptionPane.showInputDialog(null,"Enter"
                           + " number of messages you want  ");
                   if (countInput==null || countInput.isEmpty()){
                       return;
                   }
                   try { 
                   int messageCounts =Integer.parseInt(countInput);
                   
                   
                   for (int i=0; i<messageCounts ;i++){
                       
                        message =JOptionPane.showInputDialog("Enter message " 
                                + (i+1) + " (max 250 letters):");
                   
                       
                        if (message==null||message.isEmpty()){
                            JOptionPane.showMessageDialog(null," Message cannot"
                                    + " be empty ");
                            break; 
                        }
                        if (message.length() > 250) {
                            JOptionPane.showMessageDialog(null,"Message too long"
                                    + ", Max 250 characters!");
                            break; 
                        }
           
                        //---------------------------------------------------------------------------------------//
                        //inputing reciept number of the users //
                        cellNum =JOptionPane.showInputDialog("Enter recipient "
                                + "cell number "
                                + "starting with (+27), followed by 9 digits: ");
       
                        if  (!Message.checkRecipientCell(cellNum)){
                            JOptionPane.showMessageDialog(null,"Invalid Cell Number",
                                    "ERROR" ,JOptionPane.ERROR_MESSAGE);
                            break; 
                        }
                          
                        //------------------------------------------------------------------------//

                        String [] options = {"Send " , "Store" ,"Disregard"};
                        int choice = JOptionPane.showOptionDialog(null,
                                " Choose action for message " + (i+1) + ": "," "
                                + "Message Options", JOptionPane.DEFAULT_OPTION
                                ,JOptionPane.QUESTION_MESSAGE,
                                null,options,options[0]);
        
                        switch(choice){
                            
                            case 0 ://send
                                MessageStorage(message,cellNum);
                                 break ;
                                 
                            case 1: //store Message
                                    //  message ID generation and hash creation
                                    String messageId = generateMessageId();
                                    String messageHash = Message.createMessageHash(messageId, message, messageCount+1);
                                    storeMessage(new Message(messageId, message, cellNum, messageHash));
                                    JOptionPane.showMessageDialog(null,"Message stored successfully!");
                                    break;
                
                            case 2 : //disregard
                                JOptionPane.showMessageDialog(null,"Message discarded");
                                break;
                
                            default : 
                                JOptionPane.showMessageDialog(null, "Invalid choice chosen ");
                        }
                   } // End of for loop
                }catch (NumberFormatException e){
                    JOptionPane.showMessageDialog(null,"Please enter valid number ");
                }
           }
            //----------------------------------------------------------------//
            
           public void MessageStorage(String message,String cellNum){  
           if (messageCount >= MAX_MESSAGES) {
            JOptionPane.showMessageDialog(null, "Maximum message limit reached");
            return;
        }
       //Used ChatGpt for the assitance of genearting Message ID and Message Hash //
             String messageId = generateMessageId();
        String messageHash = Message.createMessageHash(messageId, message, messageCount+1);
        
        // Store message details
        receipts[messageCount] = cellNum;
        messages[messageCount] = message;
        messageIds[messageCount] = messageId;
       this.messageHash[messageCount]=messageHash;
        messageCount++;

        // Creates and stores Message Object //
        Message msg =new Message(messageId,message,cellNum,messageHash);
        storeMessage(msg);
        messageDatabase.add(msg); 
        
        //-------------------------------------------------------------------//
            //GUI for shoing ouput of everything the user enterd
        String output = "Message sent sucessfully \n"+
                        "Message ID :" + messageId +"\n"
                        +"Message Hash  :" + messageHash + "\n" 
                        +" Receipt :" + cellNum +"\n"
                        +"Message :"  + message;
                        
          JOptionPane.showMessageDialog(null, output ,"Message sent ",JOptionPane.INFORMATION_MESSAGE);
          
            }
//----------------------------------------------------------------------------//
           public void storeTexts(Message message){
               storedMessages.add(message);
         
           }
        //view all messages//
       //Reference Cgat gpt (2025) : Assistance in creating view messages via JSONFile
        private void  viewMessages(){
            if (storedMessages.isEmpty()) {
                JOptionPane.showMessageDialog(null, "No messages stored yet!");
                return;
            }
            
            StringBuilder messageList = new StringBuilder("Stored Messages:\n\n");
            for (int i = 0; i < storedMessages.size(); i++) {
                Message msg = storedMessages.get(i);
                messageList.append("Message ").append(i + 1).append(":\n");
                messageList.append("ID: ").append(msg.getMessageId()).append("\n");
                messageList.append("Content: ").append(msg.getContent()).append("\n");
                messageList.append("Recipient: ").append(msg.getReceipt()).append("\n");
                messageList.append("Hash: ").append(msg.getHash()).append("\n\n");
            }
            
            JOptionPane.showMessageDialog(null, messageList.toString(), "View Messages", JOptionPane.INFORMATION_MESSAGE);
        }
        
        //Generating message ID
        private static String generateMessageId() {
        return "MSG" + (100000 + new Random().nextInt(900000));
    }
        
        
        private void loadMessageFromFile(){
            try {
                if (Files.exists(Paths.get(JSON_FILE))) {
                    String content = new String(Files.readAllBytes(Paths.get(JSON_FILE)));
                    if (!content.trim().isEmpty()) {
                        Message[] messages = gson.fromJson(content, Message[].class);
                        if (messages != null) {
                            storedMessages.addAll(Arrays.asList(messages));
                            messageDatabase.addAll(Arrays.asList(messages));
                        }
                    }
                }
            } catch (IOException e) {
                JOptionPane.showMessageDialog(null,"Could not load messages from file: " + e.getMessage());
            }
        }
        
        
//saving messages to file with the assistance of ChatGPT //
   
    private void saveMessagesJsonToFile() {
     try(FileWriter writer = new FileWriter (JSON_FILE)){
         gson.toJson(storedMessages, writer);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Failed storing messages to JSON: " + e.getMessage());
     }
    }
    
    //method to show sender and receipt  of all sent messages //
    
    public void displaySenderAndReceipt(){
        if (messageCount==0){
            JOptionPane.showMessageDialog(null,"No Messages sent !!");
            return;
        }
        
        StringBuilder display=new StringBuilder("Sent Messages -Sender and receipt :\n\n");
        for (int i =0 ;i<messageCount ;i++){
            display.append("Message ").append(i+1).append(":\n");
            display.append("Sender :Current user \n");
            display.append("Receipt :").append(receipts[i]).append("\n\n");
            
            
        }
        JOptionPane.showMessageDialog(null,display.toString(),"Sender and Receipts ", JOptionPane.INFORMATION_MESSAGE);
        return;
        
    }
    
    //methods to display the longest message sent //
    public void displayLongestMessage(){
        if(messageCount ==0){
            JOptionPane.showMessageDialog(null, "No messages sent ");
            return ;
    }
    
   String longestMessage=messages[0];
    int longestIndex =0;
    
   //finding longest messga ewith th assistance of ChatGPT(2025)//
   for (int i=1 ;i<messageCount;i++){
       if (messages[i].length()> longestMessage.length()){
          longestMessage=messages[i];
          longestIndex= i;
          
       }
   }
   String display ="Longest Message :\n\n" +
           "Message ID :" +messageIds[longestIndex]+"\n" +
           "Length :" + longestMessage.length()+" characters\n"+
           "Receipient :" +receipts[longestIndex] +"\n" +
           "Content :" + longestMessage ;
   JOptionPane.showMessageDialog(null, display, "Longest Message ", JOptionPane.INFORMATION_MESSAGE);
    }
    
    //---------------------------------------------------------------------//
    
    
    // searching for messaageID and showing its message and recipient //
    public void searchMessagebyID(){
        if(messageCount==0){
            JOptionPane.showMessageDialog(null, "No message sent yet");
           return;
        }
    
    String searchId =JOptionPane.showInputDialog(null,"Enter Message ID to search :");
    if (searchId ==null|| searchId.isEmpty()){
        return;
    }
    
    //searching for the message ID //
    for (int i=0;i<messageCount;i++){
        if(messageIds[i].equals(searchId)){
            String display ="Message Found :\n\n" +
                    "Message ID:"+ messageIds[i]+"\n"+
                    "Recipient :" + receipts[i]+"\n"+
                    "Content :" +messages[i]+ "\n"+
                    "Hash :" + messageHash[i];
            JOptionPane.showConfirmDialog(null, display," Search result :",JOptionPane.INFORMATION_MESSAGE);
            return;
        }
    }
   JOptionPane.showMessageDialog(null, "Message ID not found !","Serach Result ",JOptionPane.ERROR_MESSAGE);
    }
    
    //searching for messages sent too a specific recipient //
    //Reference : ChatGPT(2025) assistance for searching message by receipeint //
    public void seacrhMessageByRecipient(){
        if(messageCount==0){
            JOptionPane.showMessageDialog(null, "No message sent yet !");
            return ;
        }
        String searchRecipient=JOptionPane.showInputDialog(null,"Enter reciepient cell number to search :");
        if (searchRecipient==null|| searchRecipient.isEmpty()){
            return;
        }
        StringBuilder display= new StringBuilder("Message senrt to " + searchRecipient + ":\n\n");
        boolean found =false;
        
        for(int i =0;i<messageCount;i++){
            if(receipts[i].equals(searchRecipient)){
                display.append("Message ID:").append(messageIds[i]).append("\n");
                display.append("Contact :").append(messages[i]).append("\n");
                display.append("Hash :").append(messageHash[i]).append("\n\n");
                found =true;
            }
        }
      if (!found)  {
          JOptionPane.showMessageDialog(null,"No Message found for cell number :" + searchRecipient, 
                  "Seacrh Result" , JOptionPane.ERROR_MESSAGE);
      }else{
          JOptionPane.showMessageDialog(null,display.toString(),"Message by Recipient", JOptionPane.INFORMATION_MESSAGE);
          
      }  
    }
    //deleting a Message using message hash //
    public void deleteMessagehash(){
        if(messageCount==0){
          JOptionPane.showMessageDialog(null, "No message sent ");
          return;
         
        }
        String searchHash=JOptionPane.showInputDialog(null,"Enter Message hash to delete");
        if(searchHash ==null|| searchHash.isEmpty()){
            return;
        }
        //Search for message hash //
        for(int i=0;i<messageCount;i++){
            if (messageHash[i].equals(searchHash)){
                
                //confirmning that you want to delete this message //
                int confirm=JOptionPane.showConfirmDialog(null,"Delete message  :" + messageIds[i]
                        +"\nRecipient :" +receipts[i]  
                        + "\nContent :"+messages[i],
                        "Confirm that you want to delete",JOptionPane.YES_NO_OPTION);
                        
                if (confirm ==JOptionPane.YES_OPTION){
                    //moving details to remove the message assitance of ChatGPT(2025)//
                    for (int j= i; j<messageCount- 1;j++){
                        messageIds[j]=messageIds[j +1];
                      messages[j] = messages[j+1];
                      receipts[j]=receipts[j+1];
                      messageHash[j]=messageHash[j+1];            
                       }
                    messageCount--;
                    JOptionPane.showMessageDialog(null,"Message deleted sucessfully !");
                    }else{
                    JOptionPane.showMessageDialog(null, "Delete cancelled");
                }
                        return ;       
            }
        }
        JOptionPane.showMessageDialog(null, "Message hash not found!", "Deelete Result",JOptionPane.WARNING_MESSAGE);
        
    }
    
    //display a report with full details of all sent messages with assistance from chatGPT(2025)//
    public void displayFullMessageReport(){
        if(messageCount==0){
        JOptionPane.showMessageDialog(null,"No Message sent yet");
        return;
    }
    StringBuilder report= new StringBuilder("===============Full Message Report:===============\n");
    
    report.append("Total Messages Sent: ").append(messageCount).append("\n\n");
    
     for (int i = 0; i < messageCount; i++) {
            report.append("Message ").append(i + 1).append(":\n");
            report.append("  ID: ").append(messageIds[i]).append("\n");
            report.append("  Recipient: ").append(receipts[i]).append("\n");
            report.append("  Content: ").append(messages[i]).append("\n");
            report.append("  Hash: ").append(messageHash[i]).append("\n");
            report.append("  Length: ").append(messages[i].length()).append(" characters\n");
            report.append("-".repeat(30)).append("\n");
    }
 JOptionPane.showMessageDialog(null,report.toString(), "Full Messaeg Report ",JOptionPane.INFORMATION_MESSAGE);    
}
} 


        
        
 

