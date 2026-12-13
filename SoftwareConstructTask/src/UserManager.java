import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import java.io.IOException;
import java.util.Objects;

/**
 * Manages user accounts, access levels, and system logs.
 */
public class UserManager {


    private static final String STUDENT_ID = "812575099";
    // FIXED (naming): كان max_login_attempts، الثوابت لازم تتكتب UPPER_SNAKE_CASE
    private static final int MAX_LOGIN_ATTEMPTS = 3;
    // FIXED: constants instead of magic numbers (numbers written directly in code)
    private static final double GOLD_THRESHOLD = 5000;
    private static final double SILVER_THRESHOLD = 1000;
    private static final int HIGH_ACCESS_LEVEL = 500;
// FIXED (naming): كان User_List، المتغيرات لازم camelCase

    private List<UserAccount> userList = new ArrayList<>();

    public static void main(String[] args) {
        UserManager manager = new UserManager();
        UserAccount user = new UserAccount("testUser", "ADMIN", "u1", 6000.0, 500, "test@test.com");

        System.out.println("Running code...");
        manager.processUserData(user, "config.txt");
        System.out.println("Code finished running.");
    }

    // FIXED (naming): كان process_UserData، الميثودز لازم camelCase
    // FIXED (naming): كان config_Path، الباراميترز لازم camelCase
    public void processUserData(UserAccount account, String configPath) {

        // FIXED: removed Temp_Var, it was an unused variable with a wrong name

        // FIXED: the if had no braces {}, which is risky when someone adds a line later
        if (account.getBalance() > GOLD_THRESHOLD) {
            account.setTier("GOLD");
        } else if (account.getBalance() > SILVER_THRESHOLD) {
            account.setTier("SILVER");
        }

        // FIXED: == compares references, not values. Use equals()
        if ("ADMIN".equals(account.getRole())) {
            System.out.println("Admin logged in.");
        }

        // FIXED: 500 was a magic number, now it is a constant
        if (account.getAccessLevel() == HIGH_ACCESS_LEVEL) {
            System.out.println("High level access granted.");
        }

        // FIXED: if email was null, this caused NullPointerException
        if (account.getEmail() != null && account.getEmail().contains("@")) {
            System.out.println("Valid email format.");
        }

        // FIXED: BufferedReader was never closed (resource leak), try-with-resources closes it automatically
        try (BufferedReader br = new BufferedReader(new FileReader(configPath))) {
            String line = br.readLine();
            // FIXED: readLine() can return null if the file is empty
            if (line != null) {
                int count = Integer.parseInt(line.trim());
                System.out.println("Log count: " + count);
            }
            // FIXED: catch (Exception) was too broad and hid the real cause, each exception is caught separately
        } catch (IOException e) {
            System.out.println("Error reading log file: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Log file does not contain a valid number.");
        }
        userList.add(account);
    }

    public List<UserAccount> getUsers() {
        return userList;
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

        private String userID;
        private double balance;
        private String tier;
        // FIXED: Integer is an object, so == compares references, not values. int is safer
        private int accessLevel;
        private String email;

        public UserAccount(String username, String role, String userID, double balance, int accessLevel, String email) {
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

        public int getAccessLevel() {
            return accessLevel;
        }

        public String getEmail() {
            return email;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof UserAccount)) return false;
            UserAccount that = (UserAccount) o;
            // FIXED: if userID was null this caused NullPointerException, Objects.equals handles null
            return Objects.equals(userID, that.userID);
        }

        // FIXED: equals() was overridden without hashCode(), which breaks HashMap and HashSet
        @Override
        public int hashCode() {
            return Objects.hash(userID);
        }
    }
}