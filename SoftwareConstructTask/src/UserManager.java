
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

  // Fixed: Replace the placeholder with the actual student ID.
  private static final String STUDENT_ID = "812602362";

  // Fixed: Use camelCase for instance variables.
  private final List<UserAccount> userList = new ArrayList<>();

  /**
 * Runs the user management program.
 *
 * @param args command-line arguments
 */
  public static void main(String[] args) {
    UserManager manager = new UserManager();

    UserAccount user = new UserAccount(
        "testUser", "ADMIN", "u1",
        6000.0, 500, "test@test.com");

    System.out.println("Running code...");
    manager.processUserData(user, "config.txt");
    System.out.println("Code finished running.");
  }

  /**
   * Processes user information and reads the configuration file.
   *
   * @param account    the user account to process
   * @param configPath the configuration file path
   */
  public void processUserData(UserAccount account, String configPath) {

    // Fixed: Validate required method arguments.
    Objects.requireNonNull(account, "Account cannot be null");
    Objects.requireNonNull(configPath, "Config path cannot be null");

    // Fixed: Assign a default tier to avoid leaving it null.
    if (account.getBalance() > 5000) {
      account.setTier("GOLD");
    } else if (account.getBalance() > 1000) {
      account.setTier("SILVER");
    } else {
      account.setTier("BRONZE");
    }

    // Fixed: Use equals() instead of == for String comparison.
    if ("ADMIN".equals(account.getRole())) {
      System.out.println("Admin logged in.");
    }

    // Fixed: Compare the primitive access level safely.
    if (account.getAccessLevel() == 500) {
      System.out.println("High level access granted.");
    }

    // Fixed: Validate the email format more carefully.
    if (account.getEmail().matches(
        "^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
      System.out.println("Valid email format.");
    }

    // Fixed: Use try-with-resources to close the reader automatically.
    try (BufferedReader reader = new BufferedReader(new FileReader(configPath))) {

      String line = reader.readLine();

      // Fixed: Handle an empty configuration file.
      if (line == null || line.trim().isEmpty()) {
        System.out.println("Configuration file is empty.");
        return;
      }

      // Fixed: Handle invalid numeric input.
      int count = Integer.parseInt(line.trim());

      if (count < 0) {
        System.out.println("Log count cannot be negative.");
        return;
      }

      System.out.println("Log count: " + count);

    } catch (NumberFormatException e) {
      // Fixed: Handle invalid integer values separately.
      System.out.println("Invalid log count in configuration file.");

    } catch (IOException e) {
      // Fixed: Catch file-related errors instead of generic Exception.
      System.out.println("Error reading log file: " + e.getMessage());
    }

    userList.add(account);
  }

  /**
   * Returns a read-only copy of the user list.
   *
   * @return an unmodifiable list of users
   */
  public List<UserAccount> getUsers() {

    // Fixed: Prevent external modification of the internal user list.
    return Collections.unmodifiableList(
        new ArrayList<>(userList));
  }

  /**
   * Finds a user by username.
   *
   * @param username the username to search for
   * @return the matching user, or null if not found
   */
  public UserAccount findUser(String username) {

    // Fixed: Handle null usernames safely.
    if (username == null) {
      return null;
    }

    for (UserAccount user : userList) {
      if (user.getUsername().equals(username)) {
        return user;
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
   * Represents a user account.
   */
  public static class UserAccount {

    private final String username;
    private final String role;
    private final String userId;
    private final double balance;
    private String tier;
    private final int accessLevel;
    private final String email;

    /**
     * Creates a user account.
     */
    public UserAccount(String username, String role,
        String userId, double balance,
        int accessLevel, String email) {

      // Fixed: Validate required account information.
      this.username = Objects.requireNonNull(username);
      this.role = Objects.requireNonNull(role);
      this.userId = Objects.requireNonNull(userId);
      this.email = Objects.requireNonNull(email);

      // Fixed: Prevent invalid balance values.
      if (!Double.isFinite(balance) || balance < 0) {
        throw new IllegalArgumentException(
            "Balance must be a valid non-negative number.");
      }

      this.balance = balance;
      this.accessLevel = accessLevel;
      this.tier = "BRONZE";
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
      this.tier = Objects.requireNonNull(tier);
    }

    public int getAccessLevel() {
      return accessLevel;
    }

    public String getEmail() {
      return email;
    }

    @Override
    public boolean equals(Object object) {

      // Fixed: Preserve equality contract and handle null safely.
      if (this == object) {
        return true;
      }

      if (!(object instanceof UserAccount)) {
        return false;
      }

      UserAccount that = (UserAccount) object;
      return userId.equals(that.userId);
    }

    @Override
    public int hashCode() {

      // Fixed: Add hashCode because equals() is overridden.
      return Objects.hash(userId);
    }
  }
}
