import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Manages user accounts, access levels, and system logs.
 */
public class UserManager {

    private static final String STUDENT_ID = "812521240";

    // naming: was max_login_attempts, constants should be UPPER_CASE
    private static final int MAX_LOGIN_ATTEMPTS = 3;

    // magic numbers replaced with named constants
    private static final double GOLD_BALANCE = 5000;
    private static final double SILVER_BALANCE = 1000;
    private static final int HIGH_ACCESS_LEVEL = 500;

    // naming: was User_List
    private final List<UserAccount> userList = new ArrayList<>();

    public static void main(String[] args) {
        UserManager manager = new UserManager();
        UserAccount user = new UserAccount("testUser", "ADMIN", "u1",
                6000.0, 500, "test@test.com");

        System.out.println("Running code...");
        manager.processUserData(user, "config.txt");
        System.out.println("Code finished running.");
    }

    // naming: was process_UserData and config_Path
    public void processUserData(UserAccount account, String configPath) {
        // removed unused variable Temp_Var

        // added braces to if/else
        if (account.getBalance() > GOLD_BALANCE) {
            account.setTier("GOLD");
        } else if (account.getBalance() > SILVER_BALANCE) {
            account.setTier("SILVER");
        }

        // strings were compared with == instead of equals()
        if ("ADMIN".equals(account.getRole())) {
            System.out.println("Admin logged in.");
        }

        // accessLevel was Integer, comparing Integer objects with == is unsafe
        if (account.getAccessLevel() == HIGH_ACCESS_LEVEL) {
            System.out.println("High level access granted.");
        }

        // email could be null
        if (account.getEmail() != null && account.getEmail().contains("@")) {
            System.out.println("Valid email format.");
        }

        // reader was never closed, and catching Exception hides real errors
        try (BufferedReader br = new BufferedReader(new FileReader(configPath))) {
            String line = br.readLine();
            // readLine() returns null if the file is empty
            if (line != null) {
                int count = Integer.parseInt(line.trim());
                System.out.println("Log count: " + count);
            }
        } catch (IOException e) {
            System.out.println("Error reading log file.");
        } catch (NumberFormatException e) {
            System.out.println("Log file does not contain a valid number.");
        }

        userList.add(account);
    }

    // returned the original list so it could be changed from outside
    public List<UserAccount> getUsers() {
        return Collections.unmodifiableList(userList);
    }

    public UserAccount findUser(String username) {
        for (UserAccount u : userList) {
            if (u.getUsername().equals(username)) {
                return u;
            }
        }
        return null;
    }

    public String getStudentId() {
        return STUDENT_ID;
    }

    public static class UserAccount {
        private String username;
        private String role;
        private String userId; // naming: was userID
        private double balance;
        private String tier;
        private int accessLevel;
        private String email;

        // line was too long, split it
        public UserAccount(String username, String role, String userId,
                           double balance, int accessLevel, String email) {
            this.username = username;
            this.role = role;
            this.userId = userId;
            this.balance = balance;
            this.accessLevel = accessLevel;
            this.email = email;
        }

        public String getUsername() {
            return username;
        }

        public String getRole() {
            return role;
        }

        public String getUserId() {
            return userId;
        }

        public double getBalance() {
            return balance;
        }

        public String getTier() {
            return tier;
        }

        public void setTier(String tier) {
            this.tier = tier;
        }

        public int getAccessLevel() {
            return accessLevel;
        }

        public String getEmail() {
            return email;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof UserAccount)) {
                return false;
            }
            UserAccount that = (UserAccount) o;
            return Objects.equals(userId, that.userId);
        }

        // equals() was overridden without hashCode()
        @Override
        public int hashCode() {
            return Objects.hash(userId);
        }
    }
}
