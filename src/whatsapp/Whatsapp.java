/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package whatsapp;
import javax.swing.*;
/**
 *
 * @author kamva
 */
public class Whatsapp {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        //welcome text//
         JOptionPane.showMessageDialog(null,"Welcome to QuickChat");
        
        //calling other methods in my main methid// 
        LOGIN login = new LOGIN();
        User user =new User ();
        user.displayLoginDetails();
        sendingTexts chat = new sendingTexts();
        chat.startingChat();
  
         
    }
   
    }


       