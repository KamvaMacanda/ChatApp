package whatsapp;
import javax.swing.JOptionPane ;




/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author kamva
 */
 public class LOGIN {
    //creating your objects //
    private String firstname;
    private String lastname ;
    private String username;
    private String Password;
    private String CellNum;

//---------------------------------------------------------------------------------------------------------------------------------------------------------//
//adding a defualt contrustor 
    public LOGIN() {}
    
    // getters annd setters for firstname //
    public String getfirstname ()
    { 
        return firstname ;
    }
    public void setfirstname(String firstname)
    {
        this.firstname = firstname ;
        
    }
    
    //getters and setters for lastname // 
    
    public String getlastname()
    {
        return lastname ;
    }
     public void setlastname ()
     {
         this.lastname = lastname ;
         
       }
    
   //------------getters and setters and if /else statements ---username------//
    public String getUsername() 
    {
        return username;
    }
    // reference : used ChatGPT(2025) for rgex creation for regex creation
    //for username complexity // 
    
    public boolean setusername(String input) {
        if (input == null) return false;
        String regex = "^[a-zA-Z0-9_]{1,5}$";
        if (input.length() <= 5 && input.matches(regex) && input.contains("_")) {
            this.username = input;
            return true;
            }
            return false;
    }
      
                
//-----------------------------------------------------------------------------------------------------------------------------------------------------------------------//

    //getters and getters for passwords to checkpassword 
    //complexity using if/else stats //
    public String getPassword() 
    {
        return Password;
    }
   
    // reference : ChatGPT(2025) used for the password complexity 
    //Implementation of regex //
    
    public boolean setPassword(String input ) {
             if (input == null) return false;
        String regex = "^(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!]).{8,}$";
        if (input.matches(regex)) {
            this.Password = input;
            return true;
             }
     return false;
    }
    

        //----------------------------------------------------------------------------------------------------------------------------------------------------------------------
        //getter and setters for Cell number 
        // if /else used to valdate CellNum complexity //
   public String getCellNum()
   {
       return CellNum ;
  }
   
   
     public boolean setCellNum(String input){ 
     
            if (input == null) return false;
        String regex = "^\\+27\\d{9}$";
        if (input.matches(regex)) {
            this.CellNum = input;
            return true;

                         }
     return false ;
     }
 }



    
//----------------------------------------------------------------------------------------------------------------------------------------------------------------------------//

        
        
   



