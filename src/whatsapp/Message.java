/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package whatsapp;

/**
 *
 * @author kamva
 */
public class Message {
    
     private String messageId;
    private String content;
    private String receipt;
    private String hash;

    // Constructor
    public Message(String messageId, String content, String receipt, String hash) {
        this.messageId = messageId;
        this.content = content;
        this.receipt = receipt;
        this.hash = hash;
    }

    // Getters
    public String getMessageId() {
        return messageId;
    }

    public String getContent() {
        return content;
    }

    public String getReceipt() {
        return receipt;
    }

    public String getHash() {
        return hash;
    }

    // Setters
    public void setMessageId(String messageId) {
        this.messageId = messageId;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setReceipt(String receipt) {
        this.receipt = receipt;
    }

    public void setHash(String hash) {
        this.hash = hash;
    }
    
    public static int totalMessages = 0;
    
    //methods//
        public static boolean checkRecipientCell(String CellNum ){
            if (CellNum == null) return false;
            String regex = "^\\+27\\d{9}$";
        return(CellNum.matches(regex)) ;
    }
    
     public static boolean checkMessage (String MessageID) {
        return MessageID.length()<= 10 ;
          } 
     
        //creating a Message hash ith assitance from chat gpt // 
    public static String createMessageHash (String messageId,String message,int
            messageNumber ) {
        totalMessages++;
        
        //getting the first 2 letters of message ID using chatGPT//
        String idPart= messageId.length()>= 2 ? messageId.substring(0,2) 
                :messageId ;
        
          //getfirst and last words (converted to UpperCase)
        String[]words=message.trim().split("\\s+");
        String firstWord=words.length> 0 ? words[0].toUpperCase(): "";
        String lastWord =words.length>1? words[words.length-1].toUpperCase() 
                :firstWord ;
        
        //format message hash //
        return idPart + ":" + messageNumber + ":"+ firstWord + lastWord ;
        
    } 
    
     
       public static int returnTotalMessages() {
        return totalMessages;
    }  
       
       public static String printMessages(){
          return "Total messages ->" + totalMessages ;
       }
         
       public static String checkValidMessageLength(String message){
           if (message.length()<=250){
               return "Message is ready to send";
           }else{
               //ChatGpt used for the assitance of claculating excess letters 
               int excess=message.length()-250;
               return "Message exceeds 250 letters by :" +excess + " reduce "
                       + "the size ";
           }
       }
      
      public static String checkRecipirntCellNumber (String CellNumber ){
          if (checkRecipientCell(CellNumber) ){
              return "Cell phone number succesfully added .";
              
          }else{
              return "Cell phone number is incorrectly formatted or does"
                      + " not contain and (+27) international code ";
          }
      }
      
      
      
      public static boolean checkNumberOfsentMessages(String CountInput){
       String regex ="\\d+";
         return CountInput !=null &&CountInput.matches(regex);
             }
       
}
