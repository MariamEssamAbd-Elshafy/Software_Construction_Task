import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Manages user accounts, access levels, and system logs.
 */
public class UserManager {

    private static final String STUDENT_ID = "812478648";

    private static final int MAX_LOGIN_ATTEMPTS = 3;


    private static final BigDecimal GOLD_BALANCE_THRESHOLD = new BigDecimal("5000");
    private static final BigDecimal SILVER_BALANCE_THRESHOLD = new BigDecimal("1000");
    private static final int HIGH_ACCESS_LEVEL = 500;

    private final List<UserAccount> userList = new ArrayList<>();

    public static void main(String[] args) {
        UserManager manager = new UserManager();
        UserAccount user = new UserAccount("testUser", "ADMIN", "u1",
                new BigDecimal("6000.00"), 500, "test@test.com");

        System.out.println("Running code...");
        manager.processUserData(user, "config.txt");
        System.out.println("Code finished running.");
    }

    public void processUserData(UserAccount account, String configPath) {



        if (account.getBalance().compareTo(GOLD_BALANCE_THRESHOLD) > 0) {
            account.setTier("GOLD");
        } else if (account.getBalance().compareTo(SILVER_BALANCE_THRESHOLD) > 0) {
            account.setTier("SILVER");
        }


        if ("ADMIN".equals(account.getRole())) {
            System.out.println("Admin logged in.");
        }


        if (account.getAccessLevel() == HIGH_ACCESS_LEVEL) {
            System.out.println("High level access granted.");
        }


        if (account.getEmail() != null && account.getEmail().contains("@")) {
            System.out.println("Valid email format.");
        }


        try (BufferedReader br = new BufferedReader(new FileReader(configPath))) {
            String line = br.readLine();
            int count = Integer.parseInt(line);
            System.out.println("Log count: " + count);
        } catch (IOException e) {
            System.out.println("Error reading log file: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Log file does not contain a valid number: " + e.getMessage());
        }

        userList.add(account);
    }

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
        private final String username;
        private final String role;

        private final String userID;
        private final BigDecimal balance;
        private String tier;
        private final int accessLevel;
        private final String email;

        public UserAccount(String username, String role, String userID,
                           BigDecimal balance, int accessLevel, String email) {
            this.username = username;
            this.role = role;
            this.userID = userID;
            this.balance = balance;
            this.accessLevel = accessLevel;
            this.email = email;
        }

        public String getUsername() { return username; }
        public String getRole() { return role; }
        public String getUserID() { return userID; }
        public BigDecimal getBalance() { return balance; }
        public String getTier() { return tier; }
        public void setTier(String tier) { this.tier = tier; }
        public int getAccessLevel() { return accessLevel; }
        public String getEmail() { return email; }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof UserAccount)) {
                return false;
            }
            UserAccount that = (UserAccount) o;
            return Objects.equals(userID, that.userID);
        }

ِ
        @Override
        public int hashCode() {
            return Objects.hash(userID);
        }
    }
}