/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class LoginTest {

    private Login validUser;

    @BeforeEach
    void setUp() {
        validUser = new Login("John", "Doe", "kyl_1", "Ch3ck!ng", "+27123456789");
    }

    // ==================== USERNAME VALIDATION ====================
    @Nested
    @DisplayName("checkUserName() Tests")
    class UsernameTests {

        @ParameterizedTest
        @CsvSource({
            "kyl_1, true",
            "user_, true",
            "noUnderscore, false",
            "user12345, false",
            ", false",
            "null, false"
        })
        void testUsernameValidation(String username, boolean expected) {
            Login user = new Login("Test", "User",
                    "null".equals(username) ? null : username,
                    "Pass123!", "+27123456789");
            assertEquals(expected, user.checkUserNama());
        }
    }

    // ==================== PASSWORD VALIDATION ====================
    @Nested
    @DisplayName("checkPasswordComplexity() Tests")
    class PasswordTests {

        @ParameterizedTest
        @CsvSource({
            "Ch3ck!ng, true",
            "Passw0rd!, true",
            "password1!, false",
            "Password!, false",
            "Password1, false",
            ", false",
            "null, false"
        })
        Void testPasswordValidation(String password, boolean expected) {
            Login user = new Login("John", "Doe", "kyl_1",
                    "null".equals(password) ? null : password,
                    "+27123456789");
            assertEquals(expected, user.checkPasswordComplexity());
            return null;
        }
    }

    // ==================== PHONE NUMBER VALIDATION ====================
    @Nested
    @DisplayName("checkCellPhoneNumber() Tests")
    class PhoneTests {

        @ParameterizedTest
        @CsvSource({
            "+27123456789, true",
            "+11234567890, true",
            "+1234567890123, true",
            "27123456789, false",
            "+1 23456789, false",
            "+27abc12345, false",
            ", false",
            "null, false"
        })
        void testPhoneValidation(String phone, boolean expected) {
            Login user = new Login("John", "Doe", "kyl_1", "Ch3ck!ng",
                    "null".equals(phone) ? null : phone);
            assertEquals(expected, user.checkCellPhoneNumber());
        }
    }

    // ==================== REGISTER USER TESTS ====================
    @Nested
    @DisplayName("registerUser() Tests")
    class RegisterTests {

        @Test
        @DisplayName("Successful registration")
        void testSuccessfulRegistration() {
            String result = validUser.registerUser();
            assertEquals("Username successfully captured.\n"+
                         "Password successfully captured.\n" +
                         "Cell phone number successfully added.", result);
        }

        @Test
        @DisplayName("Fails on username first (short-circuit)")
        void testRegistrationFailsUsernameFirst() {
            Login bad = new Login("John", "Doe", "baduser",
                                  "Ch3ck!ng", "+27123456789");
            assertEquals("Username is not correctly formatted.",
                         bad.registerUser());
        }

        @Test
        @DisplayName("Fails on password when username is valid")
        void testRegistrationFailsPassword() {
            Login bad = new Login("John", "Doe", "kyl_1",
                                  "weak", "+27123456789");
            assertEquals("Password is not correctly formatted.",
                         bad.registerUser());
        }

        @Test
        @DisplayName("Fails on phone when username & password valid")
        void testRegistrationFailsPhone() {
            Login bad = new Login("John", "Doe", "kyl_1",
                                  "Ch3ck!ng", "123456789");
            assertEquals("Cell phone number is incorrectly formatted.",
                         bad.registerUser());
        }
    }

    // ==================== LOGIN TESTS ====================
    @Nested
    @DisplayName("Login Tests")
    class LoginTests {

        @Test
        void testSuccessfulLogin() {
            assertTrue(validUser.loginUser("kyl_1", "Ch3ck!ng"));
        }

        @ParameterizedTest
        @CsvSource({
            "kyl_1, WrongPass1!",
            "wrong_user, Ch3ck!ng",
            "kyl_1, wrongpass"
        })
        void testFailedLogin(String user, String pass) {
            assertFalse(validUser.loginUser(user, pass));
        }

        @Test
        void testReturnLoginStatusSuccess() {
            String msg = validUser.returnLoginStatus("kyl_1", "Ch3ck!ng");
            assertEquals("Welcome John, Doe it is great to see you again.",
                         msg);
        }

        @Test
        void testReturnLoginStatusFailure() {
            String msg = validUser.returnLoginStatus("wrong", "wrong");
            assertEquals("Username or password incorrect, please try again.",
                         msg);
        }
    }
}
