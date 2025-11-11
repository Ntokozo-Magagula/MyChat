package RCmychat;

/**
 *
 * @author Ntokozo Magagula
 */
class Login {
   // Method to check the Username

    public boolean checkUsername(String username) {
        return username.length() <= 5 && username.contains("_");
    }

    // Method to check Password
    public boolean checkPasswordComplexity(String password) {
        boolean hasLength = password.length() >= 8;
        boolean hasUppercase = password.matches(".*[A-Z].*");
        boolean hasNumbers = password.matches(".*[0-9].*");
        boolean hasSpecialCharacters = password.chars().anyMatch(c -> !Character.isLetterOrDigit(c));
        return hasLength && hasUppercase && hasNumbers && hasSpecialCharacters;

    }
    // Method to check Cellphone Number

    public boolean checkCellphoneNumber(String number) {
        boolean hasDigits = number.length() == 12;
        boolean hasInternationalCode = number.startsWith("+27");
        boolean hasNumber = number.matches(".*[0-9].*");
        return hasDigits && hasInternationalCode && hasNumber;
    }
    // Method to check if the username , the passoword and the cellphone number are correct

    public String registerUSER(String username, String password, String number) {
        boolean correctUsername = checkUsername(username);
        boolean correctPassword = checkPasswordComplexity(password);
        boolean correctNumber = checkCellphoneNumber(number);

        if (!correctUsername) {
            return "Username is not correctly formatted (must contain '_' and be at most 5 characters).";
        }
        if (!correctPassword) {
            return "Password does not meet the complexity requirements (minimum 8 chars, 1 uppercase, 1 number, 1 special char).";
        }

        if (!correctNumber) {
            return "Phone number must be 12 digits and start with '+27'.";
        }
        return "The credentials you entered are correct";
    }
    //if the right username and password is used,log the user in

    public boolean loginUser(String username, String password, String newUsername, String newPassword) {
        boolean correctLogin = newUsername.equals(username) && newPassword.equals(password);
        return correctLogin;
    }
    //Display if the user enters the right credentials or not

    public String returnLoginStatus(String username, String password, String newPassword, String newUsername) {
        if (loginUser(username, password, newUsername, newPassword)) {
           
        } 
          return "Login successful";
    }  
}
