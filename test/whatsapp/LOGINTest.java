/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package whatsapp;


import org.junit.Test;
import static org.junit.Assert.*;
import whatsapp.LOGIN;
/**
 *
 * @author kamva
 */
public class LOGINTest {
    
     LOGIN login = new LOGIN();
     
    public LOGINTest() { }
    
  
    

    /**
     * Test of getUsername method, of class LOGIN.
     */ 
    @Test
    public void testinValidUsername() {
        boolean result =login.setusername("kyle!!!!");  
       assertFalse ( result);
      
        // TODO review the generated test code and remove the default call to fail.
        
    }

    /**
     * Test of setusername method, of class LOGIN.
     */
    
    @Test
    public void testvalidUsername() {
        boolean result =login.setusername("kyl_1");
        assertTrue(result);
        //String expResult = "kau_1";//
        //assertEquals ("Fasle", expResult);
        // TODO review the generated test code and remove the default call to fail.
     }

    /**
     * Test of getPassword method, of class LOGIN.
     */
    @Test
    public void testValidPassword() {
        boolean result = login.setPassword("Ch&&sec999!!");
        //assertTrue(result);
      
        // TODO review the generated test code and remove the default call to fail.
           }

    /**
     * Test of setPassword method, of class LOGIN.
     */
    @Test
    public void testinvlaidPassword() {
        boolean result =login.setPassword("password");
        assertFalse (result);
        
        // TODO review the generated test code and remove the default call to fail.
       
    }

    /**
     * Test of StringCellNum method, of class LOGIN.
     */
    @Test
    public void testValidCellNUM() {
        boolean expresult = login.setCellNum("+27838968976");
        assertTrue(expresult);
       
        // TODO review the generated test code and remove the default call to fail.
     
    }

    /**
     * Test of setCellNum method, of class LOGIN.
     */
    @Test
    public void InvalidCellNum() {
        boolean result =login.setCellNum("08966553");
       assertFalse(result);
      
    
              
        // TODO review the generated test code and remove the default call to fail.

    }


    }
    
