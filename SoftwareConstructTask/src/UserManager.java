import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;

/** Manages user accounts, access levels, and system logs. */
public class UserManager {
  private static final String STUDENT_ID = "811960418";
  private static final String ADMIN_ROLE = "ADMIN";
  private static final String GOLD_TIER = "GOLD";
  private static final String SILVER_TIER = "SILVER";

  // Named constants explain what the numeric thresholds represent.
  private static final int HIGH_ACCESS_LEVEL = 500;
  private static final double GOLD_BALANCE_THRESHOLD = 5_000.0;
  private static final double SILVER_BALANCE_THRESHOLD = 1_000.0;
  private static final double DEMO_BALANCE = 6_000.0;
  private static final Pattern BASIC_EMAIL_PATTERN =
      Pattern.compile("[^\\s@]+@[^\\s@.]+(?:\\.[^\\s@.]+)+");

  // Removed the unused login-attempt constant and temporary variable.
  private final List<UserAccount> users = new ArrayList<>();

  /**
   * Runs an example account through the manager.
   *
   * @param args optional path to the log-count file, which defaults to config.txt
   */
  public static void main(String[] args) {
    UserManager manager = new UserManager();
    UserAccount user = new UserAccount(
        "testUser", ADMIN_ROLE, "u1", DEMO_BALANCE, HIGH_ACCESS_LEVEL, "test@test.com");
    String configPath = args.length == 0 ? "config.txt" : args[0];

    System.out.println("Running code...");
    manager.processUserData(user, configPath);
    System.out.println("Code finished running.");
  }

  /**
   * Assigns an account tier, reports account and log details, and stores the account.
   *
   * @param account user account to process
   * @param configPath path to the file whose first line gives the log count
   */
  public void processUserData(UserAccount account, String configPath) {
    Objects.requireNonNull(account, "account");

    // Recompute the tier on every call so a previously assigned tier cannot go stale.
    double balance = account.getBalance();
    if (balance > GOLD_BALANCE_THRESHOLD) {
      account.setTier(GOLD_TIER);
    } else if (balance > SILVER_BALANCE_THRESHOLD) {
      account.setTier(SILVER_TIER);
    } else {
      account.setTier(null);
    }

    // Comparing role references missed equal text stored in different String objects.
    if (ADMIN_ROLE.equals(account.getRole())) {
      System.out.println("Admin logged in.");
    }

    // Comparing a nullable Integer with an int would unbox null and throw.
    if (Integer.valueOf(HIGH_ACCESS_LEVEL).equals(account.getAccessLevel())) {
      System.out.println("High level access granted.");
    }

    // Checking only for '@' accepted incomplete addresses and threw on null.
    String email = account.getEmail();
    if (email != null && BASIC_EMAIL_PATTERN.matcher(email).matches()) {
      System.out.println("Valid email format.");
    }

    reportLogCount(configPath);
    users.add(account);
  }

  private void reportLogCount(String configPath) {
    if (configPath == null) {
      System.out.println("Error reading log file: no path provided.");
      return;
    }

    // Try-with-resources closes the reader even when the log count is invalid.
    try (BufferedReader reader = Files.newBufferedReader(Path.of(configPath))) {
      String line = reader.readLine();
      if (line == null) {
        System.out.println("Invalid log count: the file is empty.");
        return;
      }
      int count = Integer.parseInt(line.strip());
      if (count < 0) {
        System.out.println("Invalid log count: expected a non-negative integer.");
        return;
      }
      System.out.println("Log count: " + count);
    } catch (NumberFormatException exception) {
      // A catch-all previously hid the difference between invalid data and I/O errors.
      System.out.println("Invalid log count: expected a non-negative integer.");
    } catch (IOException | InvalidPathException exception) {
      System.out.println("Error reading log file: " + exception.getMessage());
    }
  }

  /** Returns a snapshot of the registered accounts. */
  public List<UserAccount> getUsers() {
    // Returning the internal list let callers add or remove users without the manager.
    return List.copyOf(users);
  }

  /**
   * Finds the first registered user with the supplied username.
   *
   * @param username exact username to look up
   * @return matching account, or null if none is registered
   */
  public UserAccount findUser(String username) {
    for (UserAccount user : users) {
      if (user.getUsername().equals(username)) {
        return user;
      }
    }
    return null;
  }

  /** Returns the student's university ID. */
  public String getStudentId() {
    return STUDENT_ID;
  }

  /** Represents a user account whose identity is its user ID. */
  public static class UserAccount {
    private final String username;
    private final String role;
    private final String userId;
    private final double balance;
    private final Integer accessLevel;
    private final String email;
    private String tier;

    /**
     * Creates an account to be processed by the manager.
     *
     * @param username username used for lookup
     * @param role role assigned to the user
     * @param userId stable identifier used for equality
     * @param balance account balance used to assign a tier
     * @param accessLevel access level, or null if it is unset
     * @param email email address, or null if one was not provided
     */
    public UserAccount(String username, String role, String userId, double balance,
        Integer accessLevel, String email) {
      // A missing username or ID previously caused failures during lookup or equality.
      this.username = Objects.requireNonNull(username, "username");
      this.userId = Objects.requireNonNull(userId, "userId");
      this.role = role;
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
    public boolean equals(Object other) {
      if (this == other) {
        return true;
      }
      if (!(other instanceof UserAccount account)) {
        return false;
      }
      return userId.equals(account.userId);
    }

    @Override
    public int hashCode() {
      // Equal accounts used to hash differently because hashCode was missing.
      return userId.hashCode();
    }
  }
}
