package RCmychat;
import javax.swing.JOptionPane;
/**
 *
 * @author Ntokozo Magagula
 */
public class MyChat {

    public static void main(String[] args) {
    Login log = new Login();
    Message mes = new Message();

        // Capture the details of the user
        String name = JOptionPane.showInputDialog("Please enter your name:");
        String surname = JOptionPane.showInputDialog("Please enter your surname:");
        String username = JOptionPane.showInputDialog("Please enter your username (must contain '_' and be <= 5 characters):");
        String password = JOptionPane.showInputDialog("Please enter your password:");
        String callNum = JOptionPane.showInputDialog("Please enter your cellphone number (must start with +27...):");

        // Register user
        if (log.checkPasswordComplexity(password) && log.checkUsername(username)) {
            JOptionPane.showMessageDialog(null, log.registerUSER(username, password, callNum));

            // Re-enter login details
            String newUsername = JOptionPane.showInputDialog("Please re-enter registered username:");
            String newPass = JOptionPane.showInputDialog("Please re-enter registered password:");

            JOptionPane.showMessageDialog(null, log.returnLoginStatus(username, password, newUsername, newPass));

            if (log.loginUser(username, password, newUsername, newPass)) {
                JOptionPane.showMessageDialog(null, "Greetings, Welcome back " + name + " " + surname + ". You have successfully logged in.");

                int option;
                do {
                    String menu = "--- Welcome to ChatApp Menu ---" +
                                  "\n1) Send a message" +
                                  "\n2) View all sent messages" +
                                  "\n3) View longest sent message" +
                                  "\n4) Search message by ID" +
                                  "\n5) Search messages by recipient" +
                                  "\n6) Delete message by hash" +
                                  "\n7) View full message report" +
                                  "\n8) Quit";

                    option = Integer.parseInt(JOptionPane.showInputDialog(menu));

                    switch (option) {
                        case 1 -> mes.sendMessages();
                        case 2 -> mes.displaySentMessages(name + " " + surname);
                        case 3 -> mes.displayLongestMessage();
                        case 4 -> mes.searchByMessageID();
                        case 5 -> mes.searchByRecipient();
                        case 6 -> mes.deleteByHash();
                        case 7 -> mes.displayMessageReport();
                        case 8 -> JOptionPane.showMessageDialog(null, "Goodbye!");
                        default -> JOptionPane.showMessageDialog(null, "Invalid option! Please try again.");
                    }

                } while (option != 8);

            } else {
                JOptionPane.showMessageDialog(null, "Login failed.");
            }

        } else {
            JOptionPane.showMessageDialog(null, log.registerUSER(username, password, callNum));
        }
    }
}
