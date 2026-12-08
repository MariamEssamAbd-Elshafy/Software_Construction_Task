package softwareconstructtask;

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

  /**
   * Student identification number.
   */
  private static final String STUDENT_ID = "812603631";

  // Fixed: max_login_attempts was dead code (never used) and its name
  // broke the ConstantName rule. The field was removed.

  // Fixed: the magic numbers 5000, 1000 and 500 were pulled out into
  // named constants.

  /**
   * Balance above which the account is a gold tier.
   */
  private static final double GOLD_TIER_THRESHOLD = 5000.0;

  /**
   * Balance above which the account is a silver tier.
   */
  private static final double SILVER_TIER_THRESHOLD = 1000.0;

  /**
   * Access level that counts as high access.
   */
  private static final int HIGH_ACCESS_LEVEL = 500;

  // Fixed: renamed User_List to userList (MemberName). The field is final
  // because it is never reassigned.

  /**
   * Registered accounts.
   */
  private final List<UserAccount> userList = new ArrayList<>();

  /**
   * Entry point for running UserManager.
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

  // Fixed: renamed process_UserData to processUserData (MethodName) and
  // config_Path to configPath (ParameterName).

  /**
   * Processes user account information and reads configuration data.
   *
   * @param account    user account to process
   * @param configPath configuration file path
   */
  public void processUserData(UserAccount account, String configPath) {

    // Fixed: added null validation to prevent NullPointerException.
    if (account == null) {
      throw new IllegalArgumentException("Account cannot be null.");
    }

    // Fixed: replaced the magic numbers with named constants.
    if (account.getBalance() > GOLD_TIER_THRESHOLD) {
      account.setTier("GOLD");
    } else if (account.getBalance() > SILVER_TIER_THRESHOLD) {
      account.setTier("SILVER");
    } else {
      // Fixed: there was no branch for balances at or below silver,
      // so the tier stayed null.
      account.setTier("BASIC");
    }

    // Fixed: the unused local variable Temp_Var was removed (dead code).

    // Fixed: use equals() instead of == for String comparison.
    if ("ADMIN".equals(account.getRole())) {
      System.out.println("Admin logged in.");
    }

    // Fixed: check for null before comparing Integer values.
    if (account.getAccessLevel() != null
        && account.getAccessLevel() == HIGH_ACCESS_LEVEL) {
      System.out.println("High level access granted.");
    }

    // Fixed: added null validation before accessing the email.
    if (account.getEmail() != null
        && account.getEmail().contains("@")) {
      System.out.println("Valid email format.");
    }

    // Fixed: try-with-resources closes the reader, and readLine() is
    // checked for null before parsing.
    if (configPath != null) {
      try (BufferedReader reader = new BufferedReader(
          new FileReader(configPath))) {

        String line = reader.readLine();

        if (line != null) {
          int count = Integer.parseInt(line.trim());
          System.out.println("Log count: " + count);
        }

      } catch (IOException | NumberFormatException exception) {
        System.err.println(
            "Error reading log file: " + exception.getMessage());
      }
    }

    userList.add(account);
  }

  /**
   * Returns an unmodifiable view of registered users.
   *
   * @return unmodifiable user list
   */
  public List<UserAccount> getUsers() {
    // Fixed: prevent external code from modifying the internal list.
    return Collections.unmodifiableList(userList);
  }

  /**
   * Finds a user account by username.
   *
   * @param username username to search for
   * @return matching user or null if not found
   */
  public UserAccount findUser(String username) {
    for (UserAccount user : userList) {
      // Fixed: Objects.equals handles null values safely.
      if (Objects.equals(user.getUsername(), username)) {
        return user;
      }
    }

    return null;
  }

  /**
   * Returns the student ID.
   *
   * @return student identification number
   */
  public String getStudentId() {
    return STUDENT_ID;
  }

  /**
   * Represents a user account in the system.
   */
  public static class UserAccount {

    // Fixed: fields assigned only in the constructor are now final.
    /**
     * Account username.
     */
    private final String username;

    /**
     * Account role.
     */
    private final String role;

    /**
     * Unique user id.
     */
    private final String userId;

    /**
     * Account balance.
     */
    private final double balance;

    /**
     * Account tier.
     */
    private String tier;

    /**
     * Account access level.
     */
    private final Integer accessLevel;

    /**
     * Account email address.
     */
    private final String email;

    /**
     * Creates a new user account.
     *
     * @param username    account username
     * @param role        account role
     * @param userId      unique user ID
     * @param balance     account balance
     * @param accessLevel account access level
     * @param email       account email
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
     * Returns the account role.
     *
     * @return the role
     */
    public String getRole() {
      return role;
    }

    // Fixed: renamed getUserID to getUserId (AbbreviationAsWordInName)
    // and the field userID to userId (MemberName).

    /**
     * Returns the user id.
     *
     * @return the user id
     */
    public String getUserId() {
      return userId;
    }

    /**
     * Returns the account balance.
     *
     * @return the balance
     */
    public double getBalance() {
      return balance;
    }

    /**
     * Returns the account tier.
     *
     * @return the tier
     */
    public String getTier() {
      return tier;
    }

    /**
     * Updates the account tier.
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
    public Integer getAccessLevel() {
      return accessLevel;
    }

    /**
     * Returns the email address.
     *
     * @return the email address
     */
    public String getEmail() {
      return email;
    }

    /**
     * Checks whether two accounts have the same user ID.
     *
     * @param object object to compare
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

      // Fixed: Objects.equals prevents NullPointerException.
      return Objects.equals(userId, other.userId);
    }

    // Fixed: equals() was overridden without hashCode(), which breaks
    // the equals/hashCode contract.

    /**
     * Returns the hash code of the user account.
     *
     * @return hash code
     */
    @Override
    public int hashCode() {
      return Objects.hash(userId);
    }
  }
}

