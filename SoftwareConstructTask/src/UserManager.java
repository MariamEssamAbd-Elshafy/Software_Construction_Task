import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.regex.Pattern;

/**
 * Manages user accounts, access levels, and system logs.
 */
public final class UserManager {

  /**
   * Student ID updated from placeholder "123245657" to actual student ID.
   */
  private static final String STUDENT_ID = "808607345";

  /**
   * Problem fixed: Constant 'max_login_attempts' violated Checkstyle
   * ConstantName (must be UPPER_SNAKE_CASE) and was unused dead code.
   * Renamed to MAX_LOGIN_ATTEMPTS and exposed via getMaxLoginAttempts().
   */
  private static final int MAX_LOGIN_ATTEMPTS = 3;

  /**
   * Problem fixed: Replaced magic numbers and magic strings (5000, 1000,
   * 500, 6000.0, "GOLD", "SILVER", "ADMIN") with named constants for
   * readability, maintainability, and Checkstyle MagicNumber compliance.
   */
  private static final double GOLD_TIER_THRESHOLD = 5000.0;
  /** Balance threshold required for the SILVER tier. */
  private static final double SILVER_TIER_THRESHOLD = 1000.0;
  /** Access level value representing high-level privileges. */
  private static final int HIGH_ACCESS_LEVEL = 500;
  /** Sample initial balance used in main(). */
  private static final double SAMPLE_USER_BALANCE = 6000.0;
  /** Role constant for administrator accounts. */
  private static final String ROLE_ADMIN = "ADMIN";
  /** Tier label for GOLD accounts. */
  private static final String TIER_GOLD = "GOLD";
  /** Tier label for SILVER accounts. */
  private static final String TIER_SILVER = "SILVER";
  /** Default tier label when balance does not qualify for SILVER/GOLD. */
  private static final String TIER_STANDARD = "STANDARD";

  /**
   * Problem fixed: Simple email.contains("@") check was weak (e.g. "@"
   * passed) and threw NullPointerException if email was null.
   */
  private static final Pattern EMAIL_PATTERN =
      Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");

  /**
   * Problem fixed: Field 'User_List' violated Checkstyle MemberName
   * (must be lowerCamelCase) and was not marked final.
   */
  private final List<UserAccount> userList = new ArrayList<>();

  /**
   * Entry point to demonstrate user data processing.
   *
   * @param args command-line arguments
   */
  public static void main(final String[] args) {
    UserManager manager = new UserManager();
    UserAccount user = new UserAccount(
        "testUser",
        ROLE_ADMIN,
        "u1",
        SAMPLE_USER_BALANCE,
        HIGH_ACCESS_LEVEL,
        "test@test.com"
    );

    System.out.println("Running code...");
    manager.processUserData(user, "config.txt");
    System.out.println("Code finished running.");
  }

  /**
   * Processes a user account: assigns tier, validates role/access/email,
   * reads the log count from configPath, and stores the account.
   *
   * <p>Problems fixed:
   * <ul>
   *   <li>Renamed method 'process_UserData' to 'processUserData'
   *       (Checkstyle MethodName violation).</li>
   *   <li>Renamed parameter 'config_Path' to 'configPath'
   *       (Checkstyle ParameterName violation).</li>
   *   <li>Removed unused local variable 'Temp_Var' (Checkstyle
   *       LocalVariableName violation and dead code smell).</li>
   *   <li>Added null guard for 'account' to prevent
   *       NullPointerException.</li>
   *   <li>Refactored long method into cohesive helper methods to respect
   *       the Single Responsibility Principle.</li>
   *   <li>Prevented duplicate account insertion using equals/hashCode.</li>
   * </ul>
   *
   * @param account the user account to process
   * @param configPath path to the log count configuration file
   */
  public void processUserData(final UserAccount account,
      final String configPath) {
    if (account == null) {
      throw new IllegalArgumentException("User account cannot be null.");
    }

    assignUserTier(account);
    validateUserDetails(account);
    readLogCount(configPath);

    if (!userList.contains(account)) {
      userList.add(account);
    }
  }

  /**
   * Assigns an account tier based on the user's balance.
   *
   * <p>Problems fixed:
   * <ul>
   *   <li>Added curly braces to if/else-if blocks (Checkstyle NeedBraces
   *       and dangling-else risk).</li>
   *   <li>Replaced magic numbers/strings with named constants.</li>
   *   <li>Added an else branch assigning TIER_STANDARD so tier is never
   *       left null when balance is at or below the silver threshold.</li>
   * </ul>
   *
   * @param account the user account whose tier will be assigned
   */
  private void assignUserTier(final UserAccount account) {
    if (account.getBalance() > GOLD_TIER_THRESHOLD) {
      account.setTier(TIER_GOLD);
    } else if (account.getBalance() > SILVER_TIER_THRESHOLD) {
      account.setTier(TIER_SILVER);
    } else {
      account.setTier(TIER_STANDARD);
    }
  }

  /**
   * Checks role, access level, and email format for a user account.
   *
   * <p>Problems fixed:
   * <ul>
   *   <li>String comparison used '==' instead of '.equals()', which
   *       compares references rather than values; fixed with null-safe
   *       ROLE_ADMIN.equals(account.getRole()).</li>
   *   <li>Comparing boxed Integer with '==' (accessLevel == 500) risked
   *       NullPointerException on auto-unboxing (and Integer reference
   *       caching pitfalls outside -128..127); fixed with
   *       Objects.equals().</li>
   *   <li>Calling account.getEmail().contains("@") risked
   *       NullPointerException if email was null and accepted invalid
   *       addresses; fixed with null check and regex validation.</li>
   * </ul>
   *
   * @param account the user account to inspect
   */
  private void validateUserDetails(final UserAccount account) {
    if (ROLE_ADMIN.equals(account.getRole())) {
      System.out.println("Admin logged in.");
    }

    if (Objects.equals(account.getAccessLevel(), HIGH_ACCESS_LEVEL)) {
      System.out.println("High level access granted.");
    }

    String email = account.getEmail();
    if (email != null && EMAIL_PATTERN.matcher(email).matches()) {
      System.out.println("Valid email format.");
    }
  }

  /**
   * Reads and prints the integer log count from the given file path.
   *
   * <p>Problems fixed:
   * <ul>
   *   <li>Resource leak: BufferedReader/FileReader was never closed;
   *       fixed with try-with-resources and explicit UTF-8 charset.</li>
   *   <li>Missing validation: configPath could be null/blank and
   *       readLine() returns null on an empty file, causing
   *       NumberFormatException; added explicit checks and trim().</li>
   *   <li>Swallowing broad Exception hid the root cause; replaced with
   *       specific IOException and NumberFormatException catches that
   *       report error details to System.err.</li>
   * </ul>
   *
   * @param configPath path to the file containing the log count
   */
  private void readLogCount(final String configPath) {
    if (configPath == null || configPath.isBlank()) {
      System.err.println("Invalid config file path.");
      return;
    }

    try (BufferedReader reader = Files.newBufferedReader(
        Path.of(configPath), StandardCharsets.UTF_8)) {
      String line = reader.readLine();
      if (line == null || line.trim().isEmpty()) {
        System.err.println("Log file is empty: " + configPath);
        return;
      }
      int count = Integer.parseInt(line.trim());
      System.out.println("Log count: " + count);
    } catch (IOException e) {
      System.err.println("Error reading log file '" + configPath
          + "': " + e.getMessage());
    } catch (NumberFormatException e) {
      System.err.println("Invalid number format in log file '"
          + configPath + "': " + e.getMessage());
    }
  }

  /**
   * Returns an unmodifiable view of all stored user accounts.
   *
   * <p>Problem fixed: Previously returned the mutable internal 'userList'
   * directly, breaking encapsulation and allowing external callers to
   * mutate internal state.
   *
   * @return unmodifiable list of user accounts
   */
  public List<UserAccount> getUsers() {
    return Collections.unmodifiableList(userList);
  }

  /**
   * Finds a user account by username.
   *
   * <p>Problems fixed:
   * <ul>
   *   <li>Calling u.getUsername().equals(username) risked a
   *       NullPointerException when a stored username was null; fixed
   *       with Objects.equals().</li>
   *   <li>Returning null forced callers to remember null checks; changed
   *       return type to Optional to represent absence safely.</li>
   * </ul>
   *
   * @param username the username to search for
   * @return an Optional containing the matching account, or empty
   */
  public Optional<UserAccount> findUser(final String username) {
    if (username == null) {
      return Optional.empty();
    }
    for (UserAccount user : userList) {
      if (Objects.equals(user.getUsername(), username)) {
        return Optional.of(user);
      }
    }
    return Optional.empty();
  }

  /**
   * Returns the student ID.
   *
   * @return student ID string
   */
  public String getStudentId() {
    return STUDENT_ID;
  }

  /**
   * Returns the maximum allowed login attempts.
   *
   * @return maximum login attempts
   */
  public int getMaxLoginAttempts() {
    return MAX_LOGIN_ATTEMPTS;
  }

  /**
   * Represents a user account with credentials, balance, tier, and email.
   */
  public static final class UserAccount {

    /** Account username. */
    private final String username;
    /** Account role (e.g., ADMIN, USER). */
    private final String role;
    /**
     * Problem fixed: Field 'userID' and getter 'getUserID()' violated
     * Checkstyle AbbreviationAsWordInName / GoogleMethodName (consecutive
     * uppercase letters); renamed to 'userId' and 'getUserId()'.
     */
    private final String userId;
    /** Account balance. */
    private final double balance;
    /** Account tier (assigned based on balance). */
    private String tier;
    /** Account access level. */
    private final Integer accessLevel;
    /** Account email address. */
    private final String email;

    /**
     * Constructs a new UserAccount.
     *
     * <p>Problem fixed: Original constructor exceeded the 80-char line
     * limit, hid fields with identically named parameters, and left
     * invariant fields non-final.
     *
     * @param accountUsername the username
     * @param accountRole the user role
     * @param accountUserId the unique user identifier
     * @param initialBalance the initial account balance
     * @param accountAccessLevel the access level
     * @param accountEmail the user email address
     */
    public UserAccount(final String accountUsername,
        final String accountRole,
        final String accountUserId,
        final double initialBalance,
        final Integer accountAccessLevel,
        final String accountEmail) {
      this.username = accountUsername;
      this.role = accountRole;
      this.userId = accountUserId;
      this.balance = initialBalance;
      this.accessLevel = accountAccessLevel;
      this.email = accountEmail;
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
     * Returns the unique user ID.
     *
     * @return user ID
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
     * Returns the assigned account tier.
     *
     * @return tier
     */
    public String getTier() {
      return tier;
    }

    /**
     * Sets the account tier.
     *
     * @param newTier the tier to assign
     */
    public void setTier(final String newTier) {
      this.tier = newTier;
    }

    /**
     * Returns the user's access level.
     *
     * @return access level
     */
    public Integer getAccessLevel() {
      return accessLevel;
    }

    /**
     * Returns the user's email address.
     *
     * @return email address
     */
    public String getEmail() {
      return email;
    }

    /**
     * Compares two UserAccount instances by userId.
     *
     * <p>Problems fixed:
     * <ul>
     *   <li>Added curly braces to if statements (Checkstyle
     *       NeedBraces).</li>
     *   <li>Replaced userID.equals(that.userID) with Objects.equals()
     *       to prevent NullPointerException if userId is null.</li>
     *   <li>Implemented matching hashCode() to uphold the
     *       equals/hashCode contract.</li>
     * </ul>
     *
     * @param obj the object to compare with
     * @return true if both objects represent the same userId
     */
    @Override
    public boolean equals(final Object obj) {
      if (this == obj) {
        return true;
      }
      if (!(obj instanceof UserAccount)) {
        return false;
      }
      UserAccount that = (UserAccount) obj;
      return Objects.equals(this.userId, that.userId);
    }

    /**
     * Problem fixed: equals() was overridden without hashCode()
     * (Checkstyle EqualsHashCode violation), breaking hash-based
     * collections like HashMap and HashSet.
     *
     * @return hash code consistent with equals()
     */
    @Override
    public int hashCode() {
      return Objects.hash(userId);
    }
  }
}
