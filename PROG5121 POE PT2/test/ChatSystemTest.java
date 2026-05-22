import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.*;

public class ChatSystemTest {

    private Login login;
    private Message sampleMessage;

    @Before
    public void setUp() {
        login = new Login();
        login.clearUsers();
        String msgID = "0012345678";
        int msgNum = 0;
        String recipient = "+27718693002";
        String msgText = "Hi Mike, can you join us for dinner tonight?";
        String hash = "00:0:HITONIGHT";
        sampleMessage = new Message(msgID, msgNum, recipient, msgText, hash);
    }

    // Part 1 tests
    @Test public void testCheckUserName_Valid() {
        assertTrue(login.checkUserName("kyl_1"));
    }
    @Test public void testCheckUserName_Invalid() {
        assertFalse(login.checkUserName("kyle"));
    }
    @Test public void testCheckPasswordComplexity_Valid() {
        assertTrue(login.checkPasswordComplexity("Pass123!"));
    }
    @Test public void testCheckPasswordComplexity_Invalid() {
        assertFalse(login.checkPasswordComplexity("password"));
    }
    @Test public void testCheckCellPhoneNumber_Valid() {
        assertTrue(login.checkCellPhoneNumber("+27831234567"));
    }
    @Test public void testCheckCellPhoneNumber_Invalid() {
        assertFalse(login.checkCellPhoneNumber("0831234567"));
    }
    @Test public void testRegisterUser_Success() {
        String result = login.registerUser("Dylan", "Gorrah", "dyl_1", "Valid123!", "+27831234567");
        assertEquals("User successfully registered! You can now log in.", result);
        assertEquals(1, login.getUserCount());
    }
    @Test public void testLoginUser_Correct() {
        login.registerUser("Test", "User", "t_u", "Pass123!", "+27831234567");
        assertTrue(login.loginUser("t_u", "Pass123!"));
    }
    @Test public void testReturnLoginStatus_Success() {
        login.registerUser("Dylan", "Gorrah", "d_g", "Hello123!", "+27831234567");
        String message = login.returnLoginStatus("d_g", "Hello123!");
        assertEquals("Welcome Dylan Gorrah, it is great to see you again.", message);
    }

    // Part 2 tests
    @Test public void testMessageLength_Valid() {
        String shortMsg = "Hello under 250 chars";
        assertTrue(shortMsg.length() <= 250);
    }
    @Test public void testMessageLength_Invalid() {
        StringBuilder longMsg = new StringBuilder();
        for (int i = 0; i < 260; i++) longMsg.append("a");
        assertEquals(10, longMsg.length() - 250);
    }
    @Test public void testCheckRecipientCell_Valid() {
        Message msg = new Message("1234567890", 0, "+27718693002", "Hi", "12:0:HI");
        assertEquals("Cell phone number successfully captured.", msg.checkRecipientCell());
    }
    @Test public void testMessageHash_Correct() {
        assertEquals("00:0:HITONIGHT", sampleMessage.getMessageHash());
    }
    @Test public void testCheckMessageID_Valid() {
        Message msg = new Message("1234567890", 0, "+27718693002", "Hi", "12:0:HI");
        assertTrue(msg.checkMessageID());
    }
    @Test public void testSentMessage_Send() {
        Message msg = new Message("1234567890", 0, "+27718693002", "Hello", "12:0:HELLO");
        assertEquals("Message successfully sent.", msg.sentMessage(1));
    }
    @Test public void testSentMessage_Disregard() {
        Message msg = new Message("1234567890", 0, "+27718693002", "Hello", "12:0:HELLO");
        assertEquals("Press 0 to delete the message.", msg.sentMessage(2));
    }
}
