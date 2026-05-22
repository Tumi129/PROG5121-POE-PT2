import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class Login {
    private List<User> registeredUsers = new ArrayList<>();

    public boolean checkUserName(String username) {
        if (username == null) return false;
        return username.contains("_") && username.length() <= 5;
    }

    public boolean checkPasswordComplexity(String password) {
        if (password == null || password.length() < 8) return false;
        boolean hasUpper = false, hasDigit = false, hasSpecial = false;
        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) hasUpper = true;
            else if (Character.isDigit(c)) hasDigit = true;
            else if (!Character.isLetterOrDigit(c)) hasSpecial = true;
        }
        return hasUpper && hasDigit && hasSpecial;
    }

    public boolean checkCellPhoneNumber(String cellNumber) {
        if (cellNumber == null) return false;
        return Pattern.matches("^\\+27[0-9]{9}$", cellNumber);
    }

    // ✅ 5 parameters: firstName, lastName, username, password, cellNumber
    public String registerUser(String firstName, String lastName, String username, String password, String cellNumber) {
        for (User u : registeredUsers) {
            if (u.getUsername().equals(username))
                return "Username already exists. Please choose a different username.";
        }
        if (!checkUserName(username))
            return "Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.";
        if (!checkPasswordComplexity(password))
            return "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
        if (!checkCellPhoneNumber(cellNumber))
            return "Cell phone number incorrectly formatted or does not contain international code.";
        registeredUsers.add(new User(firstName, lastName, username, password, cellNumber));
        return "User successfully registered! You can now log in.";
    }

    public boolean loginUser(String username, String password) {
        for (User u : registeredUsers) {
            if (u.getUsername().equals(username) && u.getPassword().equals(password))
                return true;
        }
        return false;
    }

    public String returnLoginStatus(String username, String password) {
        if (loginUser(username, password)) {
            for (User u : registeredUsers) {
                if (u.getUsername().equals(username))
                    return "Welcome " + u.getFirstName() + " " + u.getLastName() + ", it is great to see you again.";
            }
            return "Login successful.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }

    // Helper methods for testing
    public void clearUsers() { registeredUsers.clear(); }
    public int getUserCount() { return registeredUsers.size(); }
}
