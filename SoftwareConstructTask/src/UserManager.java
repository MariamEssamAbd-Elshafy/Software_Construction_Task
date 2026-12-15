import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Manages user accounts, access levels, and system logs. */
public class UserManager {

  private static final String STUDENT_ID = "812530482";
  private static final int MAX_LOGIN_ATTEMPTS = 3;
  private static final double GOLD_BALANCE_THRESHOLD = 5000.0;
  private static final double SILVER_BALANCE_THRESHOLD = 1000.0;
  private static final int HIGH_ACCESS_LEVEL = 500;
  private static final String TIER_GOLD = "GOLD";
  private static final String TIER_SILVER = "SILVER";
  private static final String ROLE_ADMIN = "ADMIN";
  private static final String DEFAULT_CONFIG_PATH = "config.txt";

  private final List<UserAccount> userList = new ArrayList<>();

  /**
   * Runs sample account processing and log reading.
   *
   * @param args command-line arguments
   */
  public static void main(String[] args) {
    UserManager manager = new UserManager();
    UserAccount user =
        new UserAccount(
            "testUser", ROLE_ADMIN, "u1", 6000.0, HIGH_ACCESS_LEVEL, "test@test.com");

    System.out.println("Running code...");
    manager.processUserData(user, DEFAULT_CONFIG_PATH);
    System.out.println("Code finished running.");
  }

  /**
   * Evaluates account tier, role, access level, and email, then reads the log count.
   *
   * @param account user account to process
   * @param configPath path to the configuration/log file
   */
  public void processUserData(UserAccount account, String configPath) {
    if (account.getBalance() > GOLD_BALANCE_THRESHOLD) {
      account.setTier(TIER_GOLD);
    } else if (account.getBalance() > SILVER_BALANCE_THRESHOLD) {
      account.setTier(TIER_SILVER);
    }

    if (ROLE_ADMIN.equals(account.getRole())) {
      System.out.println("Admin logged in.");
    }

    if (account.getAccessLevel() != null && account.getAccessLevel() == HIGH_ACCESS_LEVEL) {
      System.out.println("High level access granted.");
    }

    if (account.getEmail() != null && account.getEmail().contains("@")) {
      System.out.println("Valid email format.");
    }

    try (BufferedReader br = new BufferedReader(new FileReader(configPath))) {
      String line = br.readLine();
      if (line != null) {
        int count = Integer.parseInt(line.trim());
        System.out.println("Log count: " + count);
      }
    } catch (Exception e) {
      System.out.println("Error reading log file: " + e.getMessage());
    }

    userList.add(account);
  }

  /**
   * Returns all managed user accounts.
   *
   * @return list of user accounts
   */
  public List<UserAccount> getUsers() {
    return userList;
  }

  /**
   * Finds a user account by username.
   *
   * @param username target username
   * @return matching UserAccount or null if not found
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
   * Returns the student ID associated with this submission.
   *
   * @return student ID
   */
  public String getStudentId() {
    return STUDENT_ID;
  }

  /**
   * Returns the maximum allowed login attempts.
   *
   * @return max login attempts
   */
  public int getMaxLoginAttempts() {
    return MAX_LOGIN_ATTEMPTS;
  }

  /** Represents an individual user account. */
  public static class UserAccount {
    private final String username;
    private final String role;
    private final String userID;
    private final double balance;
    private String tier;
    private final Integer accessLevel;
    private final String email;

    /**
     * Creates a new UserAccount instance.
     *
     * @param username user login name
     * @param role user role
     * @param userID unique user identifier
     * @param balance account balance
     * @param accessLevel numeric access level
     * @param email user email address
     */
    public UserAccount(
        String username,
        String role,
        String userID,
        double balance,
        Integer accessLevel,
        String email) {
      this.username = username;
      this.role = role;
      this.userID = userID;
      this.balance = balance;
      this.accessLevel = accessLevel;
      this.email = email;
    }

    /** Returns the user login name. */
    public String getUsername() {
      return username;
    }

    /** Returns the user role. */
    public String getRole() {
      return role;
    }

    /** Returns the unique user ID. */
    public String getUserID() {
      return userID;
    }

    /** Returns the account balance. */
    public double getBalance() {
      return balance;
    }

    /** Returns the assigned account tier. */
    public String getTier() {
      return tier;
    }

    /** Sets the assigned account tier. */
    public void setTier(String tier) {
      this.tier = tier;
    }

    /** Returns the numeric access level. */
    public Integer getAccessLevel() {
      return accessLevel;
    }

    /** Returns the user email address. */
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
      return Objects.equals(userID, that.userID);
    }

    @Override
    public int hashCode() {
      return Objects.hash(userID);
    }
  }
}
