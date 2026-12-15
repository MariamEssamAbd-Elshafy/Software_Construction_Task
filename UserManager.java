import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Manages user accounts, access levels, and system logs.
 */
public class UserManager {

    //declaration redundancy (declaration can have final modifier to be constant variables)
    private static final String STUDENT_ID = "811864757";

    //declaration redundancy (declaration can have final modifier to be constant variables)
    //unused declaration
    //private static final int max_login_attempts = 3;

    //permanently bound to that specific heap address
    private final List<UserAccount> User_List = new ArrayList<>();

     static void main(String[] args) {
        UserManager manager = new UserManager();
        UserAccount user = new UserAccount("testUser", "ADMIN", "u1", 6000.0, 500, "test@test.com");

        System.out.println("Running code...");
        manager.process_UserData(user, "config.txt");
        String userTier = user.getTier();
        System.out.println("user tier : "+ userTier);
        List<UserAccount> users = manager.getUsers();
        System.out.println("users : "+ users);
        System.out.println(manager.findUser(user.username));
        String id = manager.getStudentId();
        System.out.println("id : " + id);
        System.out.println("Code finished running.");
    }

    public void process_UserData(UserAccount account, String config_Path) {

        //int Temp_Var = 0;

        if (account.getBalance() > 5000) account.setTier("GOLD");
        else if (account.getBalance() > 1000) account.setTier("SILVER");

        if (Objects.equals(account.getRole(), "ADMIN")) {
            System.out.println("Admin logged in.");
        }

        if (account.getAccessLevel() == 500) {
            System.out.println("High level access granted.");
        }

        if (account.getEmail().contains("@")) {
            System.out.println("Valid email format.");
        }

        try {
            BufferedReader br = new BufferedReader(new FileReader(config_Path));
            String line = br.readLine();
            int count = Integer.parseInt(line);
            System.out.println("Log count: " + count);
        } catch (Exception e) {
            System.out.println("Error reading log file.");
        }

        User_List.add(account);
    }

    //unused declaration
    public List<UserAccount> getUsers() {
        return User_List;
    }

    //unused declaration
    //== does not work the same for objects or ref types because == checks ref equality not value equality
    public UserAccount findUser(String username) {
        for (UserAccount u : User_List) {
            if (u.getUsername().equals(username)) {
                return u;
            }
        }
        return null;
    }

    //unused declaration
    public String getStudentId() {
        return STUDENT_ID;
    }

    public static class UserAccount {
        //declaration redundancy (declaration can have final modifier to be constant variables)
        private final String username;
        private final String role;

        private final String userID;
        private final double balance;
        private String tier;
        private final Integer accessLevel;
        private final String email;

        public UserAccount(String username, String role, String userID, double balance, Integer accessLevel, String email) {
            this.username = username;
            this.role = role;
            this.userID = userID;
            this.balance = balance;
            this.accessLevel = accessLevel;
            this.email = email;
        }

        public String getUsername() { return username; }
        public String getRole() { return role; }

        //unused declaration
        //public String getUserID() { return userID; }
        public double getBalance() { return balance; }

        //unused declaration
        public String getTier() { return tier; }
        public void setTier(String tier) { this.tier = tier; }
        public Integer getAccessLevel() { return accessLevel; }
        public String getEmail() { return email; }

        //== does not work the same for objects or ref types because == checks ref equality not value equality
        //variable "that" can be replaced with pattern variable
        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof UserAccount that)) return false;
            return userID.equals(that.userID);
        }
    }
}