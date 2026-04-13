/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.login;
/*import java.util.Scanner; */

/**
 *
 * @author khany
 */
class Login { 

 

    private final String firstName; 

    private final String lastName; 

    private final String username; 

    private final String password; 

    private final String cellPhoneNumber; 

 

    public Login(String firstName, String lastName, String username, 

                 String password, String cellPhoneNumber) { 

        this.firstName = firstName; 

        this.lastName = lastName; 

        this.username = username; 

        this.password = password; 

        this.cellPhoneNumber = cellPhoneNumber; 

    } 

 

    public boolean checkUserName() { 

        return username != null && username.contains("_") && username.length() <= 5; 

    } 

 

    public boolean checkPasswordComplexity() { 

        if (password == null || password.length() < 8) return false; 

 

        boolean hasUpper = false; 

        boolean hasDigit = false; 

        boolean hasSpecial = false; 

 

        for (char c : password.toCharArray()) { 

            if (Character.isUpperCase(c)) hasUpper = true; 

            else if (Character.isDigit(c)) hasDigit = true; 

            else if (!Character.isLetterOrDigit(c)) hasSpecial = true; 

        } 

        return hasUpper && hasDigit && hasSpecial; 

    } 

 

    public boolean checkCellPhoneNumber() { 

        if (cellPhoneNumber == null) return false; 

        return cellPhoneNumber.matches("^\\+[0-9]{2,3}[0-9]{7,10}$"); 

    } 

 

    public String registerUser() { 

        if (!checkUserName()) return "Username is not correctly formatted."; 

        if (!checkPasswordComplexity()) return "Password is not correctly formatted."; 

        if (!checkCellPhoneNumber()) return "Cell phone number is incorrectly formatted."; 

         

        return "Username successfully captured.\nPassword successfully captured.\nCell phone number successfully added."; 

    } 

 

    public boolean loginUser(String enteredUsername, String enteredPassword) { 

        if (username == null || password == null) return false; 

        return username.equals(enteredUsername) && password.equals(enteredPassword); 

    } 

 

    public String returnLoginStatus(String enteredUsername, String enteredPassword) { 

        if (loginUser(enteredUsername, enteredPassword)) { 

            return "Welcome " + firstName + ", " + lastName + " it is great to see you again."; 

        } 

        return "Username or password incorrect, please try again."; 

    } 

 

    public static void main(String[] args) { 

        Login testUser = new Login("John", "Doe", "kyl_1", "Ch3ck!ng", "+27123456789"); 

         

        System.out.println("--- Registration ---"); 

        System.out.println(testUser.registerUser()); 

         

        System.out.println("\n--- Login Attempt ---"); 

        System.out.println(testUser.returnLoginStatus("kyl_1", "Ch3ck!ng")); 

    } 

} 