package softwareconstructtask;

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

  // Fix: Constant names must use uppercase letters.
  private static final String STUDENT_ID = "811975707";
  private static final int MAX_LOGIN_ATTEMPTS = 3;

  // Fix: Use camelCase instead of User_List.
  private final List<UserAccount> userList = new ArrayList<>();

  /**
   * Application entry point.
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
   * Processes user data and reads the configuration file.
   *
   * @param account user account to process
   * @param configPath configuration file path
   */
  public void processUserData(UserAccount account, String configPath) {
    // Fix: Remove the unused local variable Temp_Var.

    if (account == null) {
      throw new IllegalArgumentException("Account cannot be null.");
    }

    // Fix: Add braces to all if/else statements.
    if (account.getBalance() > 5000) {
      account.setTier("GOLD");
    } else if (account.getBalance() > 1000) {
      account.setTier("SILVER");
    }

    // Fix: Use equals instead of == for String comparison.
    if ("ADMIN".equals(account.getRole())) {
      System.out.println("Admin logged in.");
    }

    if (account.getAccessLevel() != null
        && account.getAccessLevel() == 500) {
      System.out.println("High level access granted.");
    }

    if (account.getEmail() != null
        && account.getEmail().contains("@")) {
      System.out.println("Valid email format.");
    }

    // Fix: Use try-with-resources to close the file automatically.
    try (BufferedReader reader =
             new BufferedReader(new FileReader(configPath))) {
      String line = reader.readLine();
      int count = Integer.parseInt(line);
      System.out.println("Log count: " + count);
    } catch (IOException | NumberFormatException e) {
      System.out.println("Error reading log file.");
    }

    userList.add(account);
  }

  /**
   * Returns all user accounts.
   *
   * @return list of user accounts
   */
  public List<UserAccount> getUsers() {
    return userList;
  }

  /**
   * Finds a user by username.
   *
   * @param username username to search for
   * @return matching user or null if not found
   */
  public UserAccount findUser(String username) {
    for (UserAccount user : userList) {
      if (Objects.equals(user.getUsername(), username)) {
        return user;
      }
    }
    return null;
  }

  /**
   * Returns the student ID.
   *
   * @return student ID
   */
  public String getStudentId() {
    return STUDENT_ID;
  }

  /**
   * Represents a user account.
   */
  public static class UserAccount {

    private final String username;
    private final String role;

    // Fix: Rename userID to userId.
    private final String userId;

    private final double balance;
    private String tier;
    private final Integer accessLevel;
    private final String email;

    /**
     * Creates a user account.
     *
     * @param username account username
     * @param role account role
     * @param userId account identifier
     * @param balance account balance
     * @param accessLevel account access level
     * @param email account email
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

    /**
     * Returns the username.
     *
     * @return username
     */
    public String getUsername() {
      return username;
    }

    /**
     * Returns the user role.
     *
     * @return role
     */
    public String getRole() {
      return role;
    }

    /**
     * Returns the user identifier.
     *
     * @return user identifier
     */
    public String getUserId() {
      return userId;
    }

    /**
     * Returns the account balance.
     *
     * @return balance
     */
    public double getBalance() {
      return balance;
    }

    /**
     * Returns the account tier.
     *
     * @return tier
     */
    public String getTier() {
      return tier;
    }

    /**
     * Updates the account tier.
     *
     * @param tier new account tier
     */
    public void setTier(String tier) {
      this.tier = tier;
    }

    /**
     * Returns the access level.
     *
     * @return access level
     */
    public Integer getAccessLevel() {
      return accessLevel;
    }

    /**
     * Returns the email address.
     *
     * @return email address
     */
    public String getEmail() {
      return email;
    }

    // Fix: equals and hashCode must be consistent.
    @Override
    public boolean equals(Object object) {
      if (this == object) {
        return true;
      }
      if (!(object instanceof UserAccount)) {
        return false;
      }
      UserAccount that = (UserAccount) object;
      return Objects.equals(userId, that.userId);
    }

    @Override
    public int hashCode() {
      return Objects.hash(userId);
    }
  }
}
