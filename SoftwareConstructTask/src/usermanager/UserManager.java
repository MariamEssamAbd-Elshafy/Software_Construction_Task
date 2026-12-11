package usermanager;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Manages user accounts, access levels, and system logs.
 */
public class UserManager {
  private static final String STUDENT_ID = "811866085";
  private static final int MAX_LOGIN_ATTEMPTS = 3;

  private List<UserAccount> userList = new ArrayList<>();

  /**
   * Runs the user manager application.
   *
   * @param args command-line arguments
   */
  public static void main(String[] args) {
    UserManager manager = new UserManager();
    UserAccount user = new UserAccount(
        "testUser", "ADMIN", "u1", 6000.0, 500, "test@test.com");

    System.out.println("Running code...");
    manager.processUserData(user, "config.txt");
    System.out.println("Code finished running.");
  }

  /**
   * Processes account information and reads the log count.
   *
   * @param account    the account to process
   * @param configPath the path to the configuration file
   */
  public void processUserData(UserAccount account, String configPath) {
    if (account.getBalance() > 5000) {
      account.setTier("GOLD");
    } else if (account.getBalance() > 1000) {
      account.setTier("SILVER");
    }
    /*
     *Bug fix: Use equals() to compare String contents, not references.
     */
    if ("ADMIN".equals(account.getRole())) {
      System.out.println("Admin logged in.");
    }
    if (Integer.valueOf(500).equals(account.getAccessLevel())) {
      System.out.println("High level access granted.");
    }
    if (account.getEmail() != null && account.getEmail().contains("@")) {
      System.out.println("Valid email format.");
    }

    /*
     *Bug fix: Try-with-resources closes the file automatically.
     * */
    try (BufferedReader br = new BufferedReader(new FileReader(configPath))) {
      String line = br.readLine();
      int count = Integer.parseInt(line);
      System.out.println("Log count: " + count);
    } catch (IOException | NumberFormatException e) {
      System.out.println("Error reading log file.");
    }

    userList.add(account);
  }

  /**
   * Returns the list of user accounts.
   *
   * @return the user account list
   */
  public List<UserAccount> getUsers() {
    return userList;
  }

  /**
   * Finds a user by username.
   *
   * @param username the username to search for
   * @return the matching account, or null if not found
   */
  public UserAccount findUser(String username) {
    for (UserAccount u : userList) {
      if (Objects.equals(u.getUsername(), username)) {
        return u;
      }
    }
    return null;
  }

  /**
   * Returns the student ID.
   *
   * @return the student ID
   */
  public String getStudentId() {
    return STUDENT_ID;
  }

  /**
   * Represents an individual user account.
   */
  public static class UserAccount {
    private String username;
    private String role;
    private String userId;
    private double balance;
    private String tier;
    private Integer accessLevel;
    private String email;

    /**
     * Creates a user account.
     *
     * @param username    the username
     * @param role        the account role
     * @param userId      the user ID
     * @param balance     the account balance
     * @param accessLevel the access level
     * @param email       the email address
     */
    public UserAccount(
        String username,
        String role,
        String userId,
        double balance,
        Integer accessLevel,
        String email) {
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

    public Integer getAccessLevel() {
      return accessLevel;
    }

    public String getEmail() {
      return email;
    }

    @Override
    public boolean equals(Object o) {
      // Fixing missing curly braces
      if (this == o) {
        return true;
      }
      if (!(o instanceof UserAccount)) {
        return false;
      }
      UserAccount that = (UserAccount) o;
      return Objects.equals(userId, that.userId);
    }

    // Bug fix: hashCode must be consistent with equals().
    @Override
    public int hashCode() {
      return Objects.hash(userId);
    }
  }
}
