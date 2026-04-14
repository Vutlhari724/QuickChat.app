/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package com.mycompany.quickchat.app;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Student
 */
public class QuickChatAppIT {
    
    public QuickChatAppIT() {
    }
    
    @BeforeClass
    public static void setUpClass() {
    }
    
    @AfterClass
    public static void tearDownClass() {
    }
    
    @Before
    public void setUp() {
    }
    
    @After
    public void tearDown() {
    }

    /**
     * Test of checkusername method, of class QuickChatApp.
     */
    @Test
    public void testCheckusername() {
        System.out.println("checkusername");
        String username = "";
        QuickChatApp instance = new QuickChatApp();
        boolean expResult = false;
        boolean result = instance.checkusername(username);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of chackpassword method, of class QuickChatApp.
     */
    @Test
    public void testChackpassword() {
        System.out.println("chackpassword");
        String password = "";
        QuickChatApp instance = new QuickChatApp();
        boolean expResult = false;
        boolean result = instance.chackpassword(password);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of checkpassword method, of class QuickChatApp.
     */
    @Test
    public void testCheckpassword() {
        System.out.println("checkpassword");
        String cellphone = "";
        QuickChatApp instance = new QuickChatApp();
        boolean expResult = false;
        boolean result = instance.checkpassword(cellphone);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of registeruser method, of class QuickChatApp.
     */
    @Test
    public void testRegisteruser() {
        System.out.println("registeruser");
        QuickChatApp instance = new QuickChatApp();
        instance.registeruser();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of userlogin method, of class QuickChatApp.
     */
    @Test
    public void testUserlogin() {
        System.out.println("userlogin");
        QuickChatApp instance = new QuickChatApp();
        instance.userlogin();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of main method, of class QuickChatApp.
     */
    @Test
    public void testMain() {
        System.out.println("main");
        String[] args = null;
        QuickChatApp.main(args);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
