package usermanagement;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

/**
 * Manages user accounts, access levels, and system logs.
 */
public class UserManager {

  private static final String STUDENT_ID = "812499391";

  // Remove unused MAX_LOGIN_ATTEMPTS (Dead code)

  // Variables use camelCase & made the reference final
  private final List<UserAccount> userList = new ArrayList<>();

  /**
   * Run the user management app.
   *
   * @param args command-line arguments
   */
  public static void main(String[] args) {
    UserManager manager = new UserManager();
    UserAccount user = new UserAccount("testUser", "ADMIN", "u1", 6000.0, 500, "test@test.com");

    System.out.println("Running code...");
    manager.processUserData(user, "config.txt");
    System.out.println("Code finished running.");
  }

  // Method & parameter names use camelCase
  /**
   * Process user account info and read log file.
   *
   * @param account the user acc to process
   * @param configPath the path of the config file
   */
  public void processUserData(UserAccount account, String configPath) {

    // Remove unused tempVar (Dead Code)

    // Added braces
    if (account.getBalance() > 5000) {
      account.setTier("GOLD");
    } else if (account.getBalance() > 1000) {
      account.setTier("SILVER");
    }

    // Used equals() instead of ==
    if ("ADMIN".equals(account.getRole())) {
      System.out.println("Admin logged in.");
    }

    if (account.getAccessLevel() == 500) {
      System.out.println("High level access granted.");
    }

    if (account.getEmail().contains("@")) {
      System.out.println("Valid email format.");
    }

    try {
      BufferedReader br = new BufferedReader(new FileReader(configPath));
      String line = br.readLine();
      int count = Integer.parseInt(line);
      System.out.println("Log count: " + count);
    } catch (Exception e) {
      System.out.println("Error reading log file.");
    }

    userList.add(account);
  }

  public List<UserAccount> getUsers() {
    return userList;
  }

  /**
   * Search for a user by a username.
   *
   * @param username the username to search for
   * @return the matching user or null
   */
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

  /**
   * Represent an user acc.
   */
  public static class UserAccount {
    // Made fields final to prevent unnecessary assignment
    private final String username;
    private final String role;
    // Variables use camelCase ( userID -> userId)
    private final String userId;
    private final double balance;
    private String tier;
    private final Integer accessLevel;
    private final String email;

    // Too many parameters in one line
    /**
     * Create new user acc.
     *
     * @param username the user’s name
     * @param role the user’s role
     * @param userId the user’s id
     * @param balance the acc balance
     * @param accessLevel the access level
     * @param email the user’s email
     */
    public UserAccount(String username, String role, String userId, double balance,
                       Integer accessLevel, String email) {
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

    // Variables use camelCase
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

    public Integer getAccessLevel() {
      return accessLevel;
    }

    public String getEmail() {
      return email;
    }

    // Added braces
    @Override
        public boolean equals(Object o) {
      if (this == o) {
        return true;
      }
      if (!(o instanceof UserAccount that)) {
        return false;
      }
      return userId.equals(that.userId);
    }
  }
}