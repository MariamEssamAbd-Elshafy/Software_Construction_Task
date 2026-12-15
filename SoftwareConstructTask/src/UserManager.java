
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

  // Problem: The original student ID was incorrect.
  private static final String STUDENT_ID = "812542746";

  // Problem: The original list name did not follow Java naming conventions.
  private final List<UserAccount> userList = new ArrayList<>();

  /**
   * Runs the UserManager example.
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
   * Processes a user account and reads the system configuration file.
   *
   * @param account the user account to process
   * @param configPath the path to the configuration file
   */
  public void processUserData(UserAccount account, String configPath) {

    // Problem: The original code did not assign a tier for balances of 1000 or less.
    if (account.getBalance() > 5000) {
      account.setTier("GOLD");
    } else if (account.getBalance() > 1000) {
      account.setTier("SILVER");
    } else {
      account.setTier("BRONZE");
    }

    // Problem: == compares String references instead of String contents.
    if ("ADMIN".equals(account.getRole())) {
      System.out.println("Admin logged in.");
    }

    // Problem: Comparing Integer values with == can cause incorrect results.
    if (Integer.valueOf(500).equals(account.getAccessLevel())) {
      System.out.println("High level access granted.");
    }

    // Problem: The original code could throw an exception if the email was null.
    if (account.getEmail() != null && account.getEmail().contains("@")) {
      System.out.println("Valid email format.");
    }

    // Problem: The original BufferedReader was not closed after reading.
    try (BufferedReader br = new BufferedReader(new FileReader(configPath))) {
      String line = br.readLine();

      if (line == null || line.trim().isEmpty()) {
        throw new NumberFormatException("Empty configuration file.");
      }

      int count = Integer.parseInt(line.trim());
      System.out.println("Log count: " + count);

    } catch (IOException e) {
      System.out.println("Error reading log file: " + e.getMessage());
    } catch (NumberFormatException e) {
      System.out.println("Invalid log count: " + e.getMessage());
    }

    userList.add(account);
  }

  /**
   * Returns a copy of the user list.
   *
   * @return a copy of the user list
   */
  public List<UserAccount> getUsers() {
    return new ArrayList<>(userList);
  }

  /**
   * Finds a user by username.
   *
   * @param username the username to search for
   * @return the matching user, or null if no user is found
   */
  public UserAccount findUser(String username) {
    for (UserAccount user : userList) {
      // Problem: Objects.equals safely handles null values.
      if (Objects.equals(user.getUsername(), username)) {
        return user;
      }
    }
    return null;
  }

  /**
   * Returns the student's ID.
   *
   * @return the student ID
   */
  public String getStudentId() {
    return STUDENT_ID;
  }

  /**
   * Represents a user account in the system.
   */
  public static class UserAccount {
    private final String username;
    private final String role;

    // Problem: userID did not follow the required camelCase naming style.
    private final String userId;

    private final double balance;
    private String tier;
    private final Integer accessLevel;
    private final String email;

    /**
     * Creates a user account.
     *
     * @param username the account username
     * @param role the user's role
     * @param userId the user's ID
     * @param balance the account balance
     * @param accessLevel the user's access level
     * @param email the user's email address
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
     * @return the username
     */
    public String getUsername() {
      return username;
    }

    /**
     * Returns the user's role.
     *
     * @return the user's role
     */
    public String getRole() {
      return role;
    }

    /**
     * Returns the user's ID.
     *
     * @return the user's ID
     */
    public String getUserId() {
      return userId;
    }

    /**
     * Returns the account balance.
     *
     * @return the account balance
     */
    public double getBalance() {
      return balance;
    }

    /**
     * Returns the user's tier.
     *
     * @return the user's tier
     */
    public String getTier() {
      return tier;
    }

    /**
     * Sets the user's tier.
     *
     * @param tier the tier to assign
     */
    public void setTier(String tier) {
      this.tier = tier;
    }

    /**
     * Returns the user's access level.
     *
     * @return the access level
     */
    public Integer getAccessLevel() {
      return accessLevel;
    }

    /**
     * Returns the user's email address.
     *
     * @return the email address
     */
    public String getEmail() {
      return email;
    }

    /**
     * Checks whether two user accounts have the same user ID.
     *
     * @param object the object to compare
     * @return true if both accounts have the same user ID
     */
    @Override
    public boolean equals(Object object) {
      if (this == object) {
        return true;
      }

      if (!(object instanceof UserAccount)) {
        return false;
      }

      UserAccount other = (UserAccount) object;
      return Objects.equals(userId, other.userId);
    }

    // Problem: equals() was overridden without implementing hashCode().
    @Override
    public int hashCode() {
      return Objects.hash(userId);
    }
  }
}
