package usermanager;

// Fixed: Added a package declaration and placed the file in the matching directory to
// resolve Checkstyle PackageDeclaration and avoid using the default package.
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;

/**
 * Manages user accounts, access levels, and system logs.
 */
public class UserManager {

  // Fixed: Changed placeholder STUDENT_ID ("123245657") to the actual student ID.
  private static final String STUDENT_ID = "812562037";

  // Fixed: Removed unused constant 'max_login_attempts' (dead code and violated
  // UPPER_SNAKE_CASE constant naming convention).

  // Fixed: Replaced magic numbers and repeated literals with named constants.
  private static final double GOLD_BALANCE_THRESHOLD = 5000.0;
  private static final double SILVER_BALANCE_THRESHOLD = 1000.0;
  private static final int HIGH_ACCESS_LEVEL = 500;
  private static final String TIER_GOLD = "GOLD";
  private static final String TIER_SILVER = "SILVER";
  private static final String TIER_STANDARD = "STANDARD";
  private static final String ADMIN_ROLE = "ADMIN";
  private static final Pattern EMAIL_PATTERN =
      Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

  // Fixed: Renamed 'User_List' to camelCase 'userList' (Checkstyle MemberName) and made final.
  private final List<UserAccount> userList = new ArrayList<>();

  /**
   * Entry point to demonstrate and verify user processing.
   *
   * @param args command-line arguments
   */
  public static void main(String[] args) {
    UserManager manager = new UserManager();
    UserAccount user = new UserAccount(
        "testUser", "ADMIN", "u1", 6000.0, 500, "test@test.com");

    System.out.println("Running code...");
    // Fixed: Updated call from 'process_UserData' to camelCase 'processUserData'.
    manager.processUserData(user, "config.txt");
    System.out.println("Code finished running.");
  }

  /**
   * Processes a user account by assigning its tier, validating details, reading log count,
   * and registering the account if not already present.
   *
   * @param account the user account to process
   * @param configPath path to the configuration/log file
   */
  public void processUserData(UserAccount account, String configPath) {
    // Fixed: Renamed 'process_UserData' and 'config_Path' to camelCase ('processUserData',
    // 'configPath') to satisfy Checkstyle MethodName and ParameterName rules.
    // Fixed: Added null check to prevent NullPointerException when account is null.
    if (account == null) {
      throw new IllegalArgumentException("User account must not be null.");
    }

    // Fixed: Removed unused local variable 'Temp_Var' (dead code and violated camelCase naming).

    // Fixed: Extracted cohesive helper methods instead of keeping one long method with
    // mixed responsibilities (tier assignment, detail logging, and file I/O).
    assignTier(account);
    logAccountDetails(account);
    readLogCount(configPath);

    // Fixed: Guarded against adding duplicate accounts to userList.
    if (!userList.contains(account)) {
      userList.add(account);
    }
  }

  private void assignTier(UserAccount account) {
    // Fixed: Added braces on if/else-if statements (Checkstyle NeedBraces) and added a
    // default else branch so tier does not remain null for balances <= 1000.
    if (account.getBalance() > GOLD_BALANCE_THRESHOLD) {
      account.setTier(TIER_GOLD);
    } else if (account.getBalance() > SILVER_BALANCE_THRESHOLD) {
      account.setTier(TIER_SILVER);
    } else {
      account.setTier(TIER_STANDARD);
    }
  }

  private void logAccountDetails(UserAccount account) {
    // Fixed: Replaced '==' with null-safe '.equals()' because '==' compares String references
    // rather than string contents.
    if (ADMIN_ROLE.equals(account.getRole())) {
      System.out.println("Admin logged in.");
    }

    // Fixed: Replaced 'account.getAccessLevel() == 500' (which unboxes Integer and throws
    // NullPointerException if null) with null-safe Objects.equals().
    if (Objects.equals(account.getAccessLevel(), HIGH_ACCESS_LEVEL)) {
      System.out.println("High level access granted.");
    }

    // Fixed: Replaced weak 'contains("@")' check (which also risked NullPointerException on
    // null email) with null check and regex email format validation.
    String email = account.getEmail();
    if (email != null && EMAIL_PATTERN.matcher(email).matches()) {
      System.out.println("Valid email format.");
    }
  }

  private void readLogCount(String configPath) {
    // Fixed: Added null/blank guard before opening the file to avoid NullPointerException.
    if (configPath == null || configPath.isBlank()) {
      System.err.println("Config path must not be null or empty.");
      return;
    }

    // Fixed: Used try-with-resources to prevent a BufferedReader/FileReader resource leak,
    // specified UTF-8 encoding explicitly, checked for null line on empty files, and caught
    // specific exceptions (IOException, NumberFormatException) instead of broad Exception.
    try (BufferedReader br =
        Files.newBufferedReader(Path.of(configPath), StandardCharsets.UTF_8)) {
      String line = br.readLine();
      if (line == null) {
        System.err.println("Error reading log file: file is empty.");
        return;
      }
      int count = Integer.parseInt(line.trim());
      System.out.println("Log count: " + count);
    } catch (IOException e) {
      System.err.println("Error reading log file: " + e.getMessage());
    } catch (NumberFormatException e) {
      System.err.println("Invalid log count format in file: " + e.getMessage());
    }
  }

  /**
   * Returns an unmodifiable view of registered user accounts.
   *
   * @return unmodifiable list of user accounts
   */
  public List<UserAccount> getUsers() {
    // Fixed: Returned an unmodifiable view instead of exposing the internal mutable list
    // directly (prevents external callers from breaking encapsulation).
    return Collections.unmodifiableList(userList);
  }

  /**
   * Finds a user account by username.
   *
   * @param username the username to search for
   * @return matching UserAccount, or null if not found
   */
  public UserAccount findUser(String username) {
    if (username == null) {
      return null;
    }
    for (UserAccount user : userList) {
      // Fixed: Used Objects.equals() to prevent NullPointerException if a stored user's
      // username is null.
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
   * Represents a user account with role, balance, tier, access level, and email.
   */
  public static class UserAccount {
    private final String username;
    private final String role;
    // Fixed: Renamed 'userID' to 'userId' to satisfy Checkstyle AbbreviationAsWordInName.
    private final String userId;
    private final double balance;
    private String tier;
    private final Integer accessLevel;
    private final String email;

    /**
     * Constructs a new UserAccount.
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
      // Fixed: Renamed parameter 'userID' to 'userId' and wrapped long signature <= 100 chars.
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
      // Fixed: Renamed 'getUserID' to 'getUserId' to satisfy Checkstyle AbbreviationAsWordInName.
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
    public boolean equals(Object other) {
      // Fixed: Added braces on if statements (Checkstyle NeedBraces) and used Objects.equals()
      // to avoid NullPointerException when userId is null.
      if (this == other) {
        return true;
      }
      if (!(other instanceof UserAccount)) {
        return false;
      }
      UserAccount that = (UserAccount) other;
      return Objects.equals(userId, that.userId);
    }

    // Fixed: Added missing hashCode() override to maintain the equals/hashCode contract
    // (required when overriding equals(), otherwise HashMap/HashSet behave incorrectly).
    @Override
    public int hashCode() {
      return Objects.hash(userId);
    }
  }
}
