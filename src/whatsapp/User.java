/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package whatsapp;
import javax.swing.JOptionPane;

/**
 *
 * @author kamva
 */
public class User {
    private LOGIN login = new LOGIN();
    public String Username;
    public String Password;
    public  String CellNum;
    public  String firstname ;
    public  String lastname ;
        
    public void displayLoginDetails() {
            //welcome name + surename //
        firstname =JOptionPane.showInputDialog(null," Enter you firstname :" );
        lastname =JOptionPane.showInputDialog(null," Enter your lastname : "  );
        JOptionPane.showMessageDialog(null," Welcome " + firstname + " "
                + lastname);
       
        
     //commit this and create a unit test and libary junit Package and commit// 
        
        //registration details //
        while (true){
        Username  = JOptionPane.showInputDialog(null, "Enter your registration"
                + " username,must be no more 5 chracters and contain a"
                + " underscore :"," Resgistration Username " , 
                JOptionPane.QUESTION_MESSAGE);
               
                if(login.setusername(Username))
        {
            JOptionPane.showMessageDialog(null," Username sucessfully captured ");
           break; 
        }
        else
        {
            JOptionPane.showMessageDialog(null, "Username is not"
                    + " correctly foramtted ,please"
               + " ensure that your username conatins an underscore and is "
               + "no more than five charaters in length ! ");
              }
        }
    //password check //
        while(true) {
       Password = JOptionPane.showInputDialog(null, "Enter your registration Password, must contain 8 characters, capital letter, a number and special character:",
                    "Registration Password", JOptionPane.QUESTION_MESSAGE);
            
            if (login.setPassword(Password)) {
                JOptionPane.showMessageDialog(null, "Password created successfully");
                break;
            } else {
                JOptionPane.showMessageDialog(null, "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character!",
                        "Error", JOptionPane.ERROR_MESSAGE);
           }
        }
    
        //-------------------------------------------------------------------------//
        while (true){
         CellNum = JOptionPane.showInputDialog(null, "Enter your phone number, must start with +27 followed by 9 numbers (must be a South African number):",
                    "Registration Number", JOptionPane.QUESTION_MESSAGE);
            
            if (login.setCellNum(CellNum)) {
                JOptionPane.showMessageDialog(null, "Cellphone number successfully added!");
                break;
            } else {
                JOptionPane.showMessageDialog(null, "Invalid format, must start with +27 and followed by 9 digits.",
                        "Error", JOptionPane.ERROR_MESSAGE);
        }
        }
    
            //GUI for successfully account created // 
                       
        JOptionPane.showMessageDialog(null, "You have successfully created an"
                + " account!", " Welcome ", JOptionPane.INFORMATION_MESSAGE);

            
        //login user detail //
        while (true){
        String LogUsername = JOptionPane.showInputDialog(null, "Enter your login username, must be the same as your registration username:",
                    "LOGIN", JOptionPane.OK_CANCEL_OPTION);
            
            if (LogUsername == null );
            
               if (Username.equals(LogUsername)){
                    JOptionPane.showMessageDialog(null, "  Username suceffuly added " ,"Sucess" , JOptionPane.INFORMATION_MESSAGE);
                    break;
                   
                }else{
                     JOptionPane.showMessageDialog(null, "Incorrect username " );
                                            }  
                     
                     
                     
            String LogPassword = JOptionPane.showInputDialog(null, "Enter your login password, must be the same as your registration Password:",
                    "LOGIN", JOptionPane.INFORMATION_MESSAGE);
            
            if (LogPassword == null) ;

            if ( Password.equals(LogPassword)) {
                JOptionPane.showMessageDialog(null, "You have successfully logged in! " + Username, "Success", JOptionPane.INFORMATION_MESSAGE);
                
            } else {
                JOptionPane.showMessageDialog(null, "Login failed, incorrect username or password");

        }
    }
    }
}
    

