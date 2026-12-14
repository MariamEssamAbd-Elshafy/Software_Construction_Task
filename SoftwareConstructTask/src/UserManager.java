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

    // Changed STUDENT_ID to actual student ID
    private static final String STUDENT_ID = "308601385";

    // Fixed Checkstyle ConstantName warning (was max_login_attempts)
    private static final int MAX_LOGIN_ATTEMPTS = 3;

    // Fixed magic numbers by extracting thresholds to named constants
    private static final double GOLD_TIER_THRESHOLD = 5000.0;
    private static final double SILVER_TIER_THRESHOLD = 1000.0;
    private static final int HIGH_ACCESS_LEVEL = 500;

    // Fixed Checkstyle MemberName warning (was User_List)
    private final List<UserAccount> userList = new ArrayList<>();

    public static void main(String[] args) {
        UserManager manager = new UserManager();
        UserAccount user = new UserAccount(
                "testUser", "ADMIN", "u1", 6000.0, 500, "test@test.com");

        System.out.println("Running code...");
        manager.processUserData(user, "config.txt");
        System.out.println("Code finished running.");
    }

    // Fixed MethodName (process_UserData) & ParameterName (config_Path)
    public void processUserData(UserAccount account, String configPath) {
        // Fixed potential NullPointerException if account is null
        if (account == null) {
            System.out.println("Account cannot be null.");
            return;
        }

        // Removed unused Temp_Var (dead code + LocalVariableName warning)

        // Added braces to if/else-if and replaced magic numbers with constants
        if (account.getBalance() > GOLD_TIER_THRESHOLD) {
            account.setTier("GOLD");
        } else if (account.getBalance() > SILVER_TIER_THRESHOLD) {
            account.setTier("SILVER");
        }

        // Fixed String comparison: '==' compares references, use .equals()
        if ("ADMIN".equals(account.getRole())) {
            System.out.println("Admin logged in.");
        }

        // Fixed Integer comparison: '==' can NPE & fails outside -128..127
        if (Integer.valueOf(HIGH_ACCESS_LEVEL)
                .equals(account.getAccessLevel())) {
            System.out.println("High level access granted.");
        }

        // Fixed potential NullPointerException when email is null
        if (account.getEmail() != null && account.getEmail().contains("@")) {
            System.out.println("Valid email format.");
        }

        // Fixed resource leak (unclosed BufferedReader) via try-with-resources,
        // added null checks, and caught specific exceptions
        if (configPath != null) {
            try (BufferedReader br = new BufferedReader(new FileReader(configPath))) {
                String line = br.readLine();
                if (line != null) {
                    int count = Integer.parseInt(line.trim());
                    System.out.println("Log count: " + count);
                } else {
                    System.out.println("Config file is empty.");
                }
            } catch (IOException e) {
                System.out.println("Error reading log file: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Invalid number in log file: "
                        + e.getMessage());
            }
        }

        userList.add(account);
    }

    // Fixed encapsulation: return unmodifiable list to prevent mutation
    public List<UserAccount> getUsers() {
        return Collections.unmodifiableList(userList);
    }

    public UserAccount findUser(String username) {
        if (username == null) {
            return null;
        }
        for (UserAccount u : userList) {
            // Fixed potential NullPointerException if u.getUsername() is null
            if (username.equals(u.getUsername())) {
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
        private String userID;
        private double balance;
        private String tier;
        private Integer accessLevel;
        private String email;

        public UserAccount(String username, String role, String userID,
                double balance, Integer accessLevel, String email) {
            this.username = username;
            this.role = role;
            this.userID = userID;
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

        public String getUserID() {
            return userID;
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

        public Integer getAccessLevel() {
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
            // Fixed potential NPE if userID is null using Objects.equals
            return Objects.equals(userID, that.userID);
        }

        // Fixed equals/hashCode contract: hashCode() was missing
        @Override
        public int hashCode() {
            return Objects.hash(userID);
        }
    }
}
