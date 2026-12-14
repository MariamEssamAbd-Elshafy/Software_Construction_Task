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

  private static final String STUDENT_ID = "811933195";

  // FIXED: magic numbers (5000, 1000, 500) were hard-coded in the logic.
  // They are now named constants.
  private static final double GOLD_BALANCE_THRESHOLD = 5000.0;
  private static final double SILVER_BALANCE_THRESHOLD = 1000.0;
  private static final int HIGH_ACCESS_LEVEL = 500;
  private static final String ADMIN_ROLE = "ADMIN";

  // FIXED: magic numbers used in main() for the demo user.
  private static final double DEMO_BALANCE = 6000.0;
  private static final int DEMO_ACCESS_LEVEL = 500;

  // FIXED: 'max_login_attempts' was unused and violated the constant naming
  // convention (UPPER_SNAKE_CASE), so it was removed.

  // FIXED: 'User_List' violated the camelCase naming convention. The field
  // is also final because the reference never changes.
  private final List<UserAccount> userList = new ArrayList<>();

  /**
   * Entry point used to try out the code.
   *
   * @param args command line arguments (not used)
   */
  public static void main(String[] args) {
    UserManager manager = new UserManager();
    UserAccount user = new UserAccount("testUser", ADMIN_ROLE, "u1",
        DEMO_BALANCE, DEMO_ACCESS_LEVEL, "test@test.com");

    System.out.println("Running code...");
    manager.processUserData(user, "config.txt");
    System.out.println("Code finished running.");
  }

  /**
   * Processes a user account: sets the tier, checks role, access level and
   * email, reads the log count from the config file, then stores the user.
   *
   * @param account the account to process
   * @param configPath path of the config file that holds the log count
   */
  // FIXED: method name 'process_UserData' and parameter 'config_Path'
  // violated the camelCase naming convention.
  // FIXED: the method was doing too many things at once (long method smell),
  // so it was split into small single-purpose methods.
  public void processUserData(UserAccount account, String configPath) {
    // FIXED: no null check, a null account crashed with NullPointerException.
    if (account == null) {
      throw new IllegalArgumentException("account must not be null");
    }

    // FIXED: removed the unused local variable 'Temp_Var' (dead code and
    // bad naming).

    updateTier(account);
    checkRole(account);
    checkAccessLevel(account);
    checkEmail(account);
    readLogCount(configPath);

    userList.add(account);
  }

  private void updateTier(UserAccount account) {
    // FIXED: if/else without braces is error-prone, braces were added.
    // FIXED: magic numbers replaced with named constants.
    if (account.getBalance() > GOLD_BALANCE_THRESHOLD) {
      account.setTier("GOLD");
    } else if (account.getBalance() > SILVER_BALANCE_THRESHOLD) {
      account.setTier("SILVER");
    }
  }

  private void checkRole(UserAccount account) {
    // FIXED: Strings were compared with '==' which compares references, not
    // content. Use equals() with the literal first to avoid a
    // NullPointerException if the role is null.
    if (ADMIN_ROLE.equals(account.getRole())) {
      System.out.println("Admin logged in.");
    }
  }

  private void checkAccessLevel(UserAccount account) {
    // FIXED: accessLevel was an Integer compared with '=='. It is now a
    // primitive int, so the comparison is safe and never null.
    if (account.getAccessLevel() == HIGH_ACCESS_LEVEL) {
      System.out.println("High level access granted.");
    }
  }

  private void checkEmail(UserAccount account) {
    // FIXED: getEmail() could return null, which caused a
    // NullPointerException on contains(). Added a null check.
    String email = account.getEmail();
    if (email != null && email.contains("@")) {
      System.out.println("Valid email format.");
    }
  }

  private void readLogCount(String configPath) {
    // FIXED: the BufferedReader was never closed (resource leak).
    // try-with-resources closes it automatically.
    try (BufferedReader reader = new BufferedReader(new FileReader(configPath))) {
      String line = reader.readLine();
      int count = Integer.parseInt(line);
      System.out.println("Log count: " + count);
    } catch (IOException e) {
      // FIXED: catching the generic 'Exception' hid the real problem and the
      // error message was swallowed. Specific exceptions are caught now and
      // their messages are printed.
      System.out.println("Error reading log file: " + e.getMessage());
    } catch (NumberFormatException e) {
      System.out.println("Log file does not contain a valid number: " + e.getMessage());
    }
  }

  /**
   * Returns a read-only view of all users.
   *
   * @return unmodifiable list of users
   */
  public List<UserAccount> getUsers() {
    // FIXED: returning the internal list exposed it to outside changes
    // (broken encapsulation). An unmodifiable view is returned instead.
    return Collections.unmodifiableList(userList);
  }

  /**
   * Finds a user by username.
   *
   * @param username the username to look for
   * @return the matching account, or null if not found
   */
  public UserAccount findUser(String username) {
    for (UserAccount account : userList) {
      if (account.getUsername().equals(username)) {
        return account;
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
   * Represents a single user account.
   */
  public static class UserAccount {
    // FIXED: fields that never change after construction are now final.
    private final String username;
    private final String role;
    // FIXED: 'userID' had two consecutive capital letters (abbreviation in
    // name), renamed to 'userId'.
    private final String userId;
    private final double balance;
    private String tier;
    // FIXED: was 'Integer' (boxed type, can be null and caused the '=='
    // pitfall). Changed to primitive int.
    private final int accessLevel;
    private final String email;

    /**
     * Creates a new user account.
     *
     * @param username the username
     * @param role the role, for example ADMIN
     * @param userId the unique user id
     * @param balance the account balance
     * @param accessLevel the access level
     * @param email the email address
     */
    public UserAccount(String username, String role, String userId,
        double balance, int accessLevel, String email) {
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
     * Returns the role.
     *
     * @return the role
     */
    public String getRole() {
      return role;
    }

    /**
     * Returns the user id.
     *
     * @return the user id
     */
    // FIXED: renamed from 'getUserID' to 'getUserId' (abbreviation in name).
    public String getUserId() {
      return userId;
    }

    /**
     * Returns the balance.
     *
     * @return the balance
     */
    public double getBalance() {
      return balance;
    }

    /**
     * Returns the tier.
     *
     * @return the tier
     */
    public String getTier() {
      return tier;
    }

    /**
     * Sets the tier.
     *
     * @param tier the new tier
     */
    public void setTier(String tier) {
      this.tier = tier;
    }

    /**
     * Returns the access level.
     *
     * @return the access level
     */
    public int getAccessLevel() {
      return accessLevel;
    }

    /**
     * Returns the email.
     *
     * @return the email
     */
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
      // FIXED: Objects.equals avoids a NullPointerException if userId is null.
      return Objects.equals(userId, that.userId);
    }

    // FIXED: equals() was overridden without hashCode(), which breaks the
    // general contract and causes bugs in HashMap/HashSet.
    @Override
    public int hashCode() {
      return Objects.hash(userId);
    }
  }
}