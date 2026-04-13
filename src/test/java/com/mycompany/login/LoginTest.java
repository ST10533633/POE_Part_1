/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package com.mycompany.login;

import org.junit.Test;
import static org.junit.Assert.*;
import org.junit.jupiter.api.BeforeEach;

/**
 *
 * @author khany
 */
class LoginTest { 

 

    private Login validUser; 

    private Login invalidUser; 

 

    @BeforeEach 

    void setUp() { 

        // Valid user used in most tests 

        validUser = new Login("John", "Doe", "kyl_1", "Ch3ck!ng", "+27123456789"); 

         

        // Invalid example for quick reference 

        invalidUser = new Login("Jane", "Smith", "invaliduser", "weak", "invalidphone"); 

    } 

 

    // ==================== USERNAME TESTS ==================== 

    @Test 

    void testValidUsername() { 

        assertTrue(validUser.checkUserName()); 

    } 

 

    @Test 

    void testUsernameMustContainUnderscore() { 

        Login user = new Login("Test", "User", "noUnderscore", "Pass123!", "+27123456789"); 

        assertFalse(user.checkUserName()); 

    } 

 

    @Test 

    void testUsernameMaxLength5() { 

        Login user = new Login("Test", "User", "user_123", "Pass123!", "+27123456789"); 

        assertFalse(user.checkUserName()); // length = 8 > 5 

    } 

 

    @Test 

    void testNullUsername() { 

        Login user = new Login("Test", "User", null, "Pass123!", "+27123456789"); 

        assertFalse(user.checkUserName()); 

    } 

 

    // ==================== PASSWORD TESTS ==================== 

    @Test 

    void testValidPassword() { 

        assertTrue(validUser.checkPasswordComplexity()); 

    } 

 

    @Test 

    void testPasswordTooShort() { 

        Login user = new Login("John", "Doe", "kyl_1", "Short1!", "+27123456789"); 

        assertFalse(user.checkPasswordComplexity()); 

    } 

 

    @Test 

    void testPasswordNoUppercase() { 

        Login user = new Login("John", "Doe", "kyl_1", "password1!", "+27123456789"); 

        assertFalse(user.checkPasswordComplexity()); 

    } 

 

    @Test 

    void testPasswordNoDigit() { 

        Login user = new Login("John", "Doe", "kyl_1", "Password!", "+27123456789"); 

        assertFalse(user.checkPasswordComplexity()); 

    } 

 

    @Test 

    void testPasswordNoSpecialChar() { 

        Login user = new Login("John", "Doe", "kyl_1", "Password1", "+27123456789"); 

        assertFalse(user.checkPasswordComplexity()); 

    } 

 

    @Test 

    void testNullPassword() { 

        Login user = new Login("John", "Doe", "kyl_1", null, "+27123456789"); 

        assertFalse(user.checkPasswordComplexity()); 

    } 

 

    // ==================== PHONE NUMBER TESTS ==================== 

    @Test 

    void testValidPhoneNumber() { 

        assertTrue(validUser.checkCellPhoneNumber()); 

    } 

 

    @Test 

    void testPhoneNumberMustStartWithPlus() { 

        Login user = new Login("John", "Doe", "kyl_1", "Ch3ck!ng", "27123456789"); 

        assertFalse(user.checkCellPhoneNumber()); 

    } 

 

    @Test 

    void testNullPhoneNumber() { 

        Login user = new Login("John", "Doe", "kyl_1", "Ch3ck!ng", null); 

        assertFalse(user.checkCellPhoneNumber()); 

    } 

 

    @Test 

    void testInvalidPhoneFormat() { 

        Login user = new Login("John", "Doe", "kyl_1", "Ch3ck!ng", "+27abc12345"); 

        assertFalse(user.checkCellPhoneNumber()); 

    } 

 

    // ==================== REGISTER USER TESTS ==================== 

    @Test 

    void testSuccessfulRegistration() { 

        String result = validUser.registerUser(); 

        assertEquals("Username successfully captured.\nPassword successfully captured.\nCell phone number successfully added.",  

                     result); 

    } 

 

    @Test 

    void testRegistrationFailsOnBadUsernameFirst() { 

        Login user = new Login("John", "Doe", "baduser", "Ch3ck!ng", "+27123456789"); 

        String result = user.registerUser(); 

        assertEquals("Username is not correctly formatted.", result); 

    } 

 

    @Test 

    void testRegistrationFailsOnBadPassword() { 

        Login user = new Login("John", "Doe", "kyl_1", "weakpass", "+27123456789"); 

        String result = user.registerUser(); 

        assertEquals("Password is not correctly formatted.", result); 

    } 

 

    @Test 

    void testRegistrationFailsOnBadPhone() { 

        Login user = new Login("John", "Doe", "kyl_1", "Ch3ck!ng", "123456789"); 

        String result = user.registerUser(); 

        assertEquals("Cell phone number is incorrectly formatted.", result); 

    } 

 

    // ==================== LOGIN TESTS ==================== 

    @Test 

    void testSuccessfulLogin() { 

        assertTrue(validUser.loginUser("kyl_1", "Ch3ck!ng")); 

    } 

 

    @Test 

    void testFailedLoginWrongPassword() { 

        assertFalse(validUser.loginUser("kyl_1", "WrongPass1!")); 

    } 

 

    @Test 

    void testFailedLoginWrongUsername() { 

        assertFalse(validUser.loginUser("wrong_user", "Ch3ck!ng")); 

    } 

 

    @Test 

    void testReturnLoginStatusSuccess() { 

        String message = validUser.returnLoginStatus("kyl_1", "Ch3ck!ng"); 

        assertEquals("Welcome John, Doe it is great to see you again.", message); 

    } 

 

    @Test 

    void testReturnLoginStatusFailure() { 

        String message = validUser.returnLoginStatus("wrong", "wrong"); 

        assertEquals("Username or password incorrect, please try again.", message); 

    } 

}