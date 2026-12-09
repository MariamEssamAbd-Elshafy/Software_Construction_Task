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

  // Fix: Updated STUDENT_ID from the placeholder to the actual university student ID.
  private static final String STUDENT_ID = "812087757";

  // Fix: Replaced magic numbers and strings with named constants for readability and maintenance.
  private static final double GOLD_TIER_THRESHOLD = 5000.0;
  private static final double SILVER_TIER_THRESHOLD = 1000.0;
  private static final int HIGH_ACCESS_LEVEL = 500;
  private static final String TIER_GOLD = "GOLD";
  private static final String TIER_SILVER = "SILVER";
  private static final String TIER_STANDARD = "STANDARD";
  private static final String ROLE_ADMIN = "ADMIN";

  // Fix: Removed unused constant 'max_login_attempts' (Dead Code smell & naming violation).
  // Fix: Renamed 'User_List' to 'userList' to follow camelCase naming conventions.
  private final List<UserAccount> userList = new ArrayList<>();

  /**
   * Entry point to demonstrate user account processing.
   *
   * @param args command-line arguments
   */
  public static void main(String[] args) {
    UserManager manager = new UserManager();
    UserAccount user =
        new UserAccount("testUser", "ADMIN", "u1", 6000.0, 500, "test@test.com");

    System.out.println("Running code...");
    manager.processUserData(user, "config.txt");
    System.out.println("Code finished running.");
  }

  /**
   * Validates and processes a user account, assigns its tier, and reads log configuration.
   *
   * @param account the user account to process
   * @param configPath path to the log configuration file
   */
  // Fix: Renamed 'process_UserData' and 'config_Path' to camelCase to fix Checkstyle warnings.
  public void processUserData(UserAccount account, String configPath) {
    // Fix: Removed unused local variable 'Temp_Var' (Dead Code smell & naming violation).

    // Fix: Added null check on 'account' to prevent NullPointerException.
    if (account == null) {
      throw new IllegalArgumentException("User account must not be null.");
    }

    // Fix: Added braces '{}' to if/else blocks and handled default tier when balance <= 1000.
    if (account.getBalance() > GOLD_TIER_THRESHOLD) {
      account.setTier(TIER_GOLD);
    } else if (account.getBalance() > SILVER_TIER_THRESHOLD) {
      account.setTier(TIER_SILVER);
    } else {
      account.setTier(TIER_STANDARD);
    }

    // Fix: Used .equals() instead of '==' for String comparison to avoid reference comparison bug.
    if (ROLE_ADMIN.equals(account.getRole())) {
      System.out.println("Admin logged in.");
    }

    // Fix: Used Objects.equals() instead of '==' on Integer wrapper to avoid NullPointerException.
    if (Objects.equals(account.getAccessLevel(), HIGH_ACCESS_LEVEL)) {
      System.out.println("High level access granted.");
    }

    // Fix: Added null check before calling .contains() on email to prevent NullPointerException.
    if (account.getEmail() != null && account.getEmail().contains("@")) {
      System.out.println("Valid email format.");
    }

    // Fix: Extracted file reading into a dedicated helper method (Single Responsibility Principle).
    readLogCount(configPath);

    userList.add(account);
  }

  /**
   * Reads the log count from the specified configuration file safely.
   *
   * @param configPath path to the configuration file
   */
  private void readLogCount(String configPath) {
    if (configPath == null || configPath.isEmpty()) {
      System.out.println("Invalid log file path.");
      return;
    }

    // Fix: Used try-with-resources to close BufferedReader automatically (prevents resource leak)
    // and caught specific exceptions instead of generic 'Exception'.
    try (BufferedReader reader = new BufferedReader(new FileReader(configPath))) {
      String line = reader.readLine();
      if (line == null) {
        System.out.println("Log file is empty.");
        return;
      }
      int count = Integer.parseInt(line.trim());
      System.out.println("Log count: " + count);
    } catch (IOException | NumberFormatException e) {
      System.out.println("Error reading log file: " + e.getMessage());
    }
  }

  /**
   * Returns an unmodifiable view of registered users.
   *
   * @return unmodifiable list of user accounts
   */
  public List<UserAccount> getUsers() {
    // Fix: Returned an unmodifiable list instead of exposing the internal mutable list directly.
    return Collections.unmodifiableList(userList);
  }

  /**
   * Searches for a user account by username.
   *
   * @param username the username to search for
   * @return matching UserAccount, or null if not found
   */
  public UserAccount findUser(String username) {
    if (username == null) {
      return null;
    }

    for (UserAccount user : userList) {
      // Fix: Used Objects.equals() to avoid NullPointerException if a stored username is null.
      if (Objects.equals(user.getUsername(), username)) {
        return user;
      }
    }
    return null;
  }

  /**
   * Returns the student ID associated with this submission.
   *
   * @return student ID string
   */
  public String getStudentId() {
    return STUDENT_ID;
  }

  /**
   * Represents a user account entity.
   */
  public static class UserAccount {

    private String username;
    private String role;
    // Fix: Renamed 'userID' to 'userId' to comply with camelCase abbreviation naming rules.
    private String userId;
    private double balance;
    private String tier;
    private Integer accessLevel;
    private String email;

    /**
     * Constructs a new UserAccount instance.
     *
     * @param username account username
     * @param role user role
     * @param userId unique user identifier
     * @param balance account balance
     * @param accessLevel numeric access level
     * @param email user email address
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

    // Fix: Renamed 'getUserID' to 'getUserId' to comply with Checkstyle naming rules.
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
    public boolean equals(Object obj) {
      if (this == obj) {
        return true;
      }
      if (!(obj instanceof UserAccount)) {
        return false;
      }
      UserAccount that = (UserAccount) obj;
      // Fix: Used Objects.equals() instead of userID.equals() to prevent NullPointerException.
      return Objects.equals(userId, that.userId);
    }

    // Fix: Overrode hashCode() alongside equals() to uphold the Java equals/hashCode contract.
    @Override
    public int hashCode() {
      return Objects.hash(userId);
    }
  }
}