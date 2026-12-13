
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
  private static final String STUDENT_ID = "812575099";
  // FIXED (naming): was max_login_attempts, constants must be UPPER_SNAKE_CASE
  private static final int MAX_LOGIN_ATTEMPTS = 3;
  // FIXED: constants instead of magic numbers (numbers written directly in code)
  private static final double GOLD_THRESHOLD = 5000;
  private static final double SILVER_THRESHOLD = 1000;
  private static final int HIGH_ACCESS_LEVEL = 500;
  // FIXED (naming): was User_List, variables must be camelCase
  private List<UserAccount> userList = new ArrayList<>();

  /** Runs a simple test of the user manager. */
  public static void main(String[] args) {
    UserManager manager = new UserManager();
    UserAccount user = new UserAccount(
        "testUser", "ADMIN", "u1", 6000.0, 500, "test@test.com");
    System.out.println("Running code...");
    manager.processUserData(user, "config.txt");
    System.out.println("Code finished running.");
  }

  // FIXED (naming): was process_UserData, methods must be camelCase
  // FIXED (naming): was config_Path, parameters must be camelCase
  /** Processes a user account and reads the log count from a config file. */
  public void processUserData(UserAccount account, String configPath) {
    // FIXED: removed Temp_Var, it was an unused variable with a wrong name

    // FIXED: the if had no braces {}, which is risky when someone adds a line later
    if (account.getBalance() > GOLD_THRESHOLD) {
      account.setTier("GOLD");
    } else if (account.getBalance() > SILVER_THRESHOLD) {
      account.setTier("SILVER");
    }

    // FIXED: == compares references, not values. Use equals()
    if ("ADMIN".equals(account.getRole())) {
      System.out.println("Admin logged in.");
    }

    // FIXED: 500 was a magic number, now it is a constant
    if (account.getAccessLevel() == HIGH_ACCESS_LEVEL) {
      System.out.println("High level access granted.");
    }

    // FIXED: if email was null, this caused NullPointerException
    if (account.getEmail() != null && account.getEmail().contains("@")) {
      System.out.println("Valid email format.");
    }

    // FIXED: BufferedReader was never closed (resource leak),
    // try-with-resources closes it automatically
    try (BufferedReader br = new BufferedReader(new FileReader(configPath))) {
      String line = br.readLine();
      // FIXED: readLine() can return null if the file is empty
      if (line != null) {
        int count = Integer.parseInt(line.trim());
        System.out.println("Log count: " + count);
      }
      // FIXED: catch (Exception) was too broad and hid the real cause,
      // each exception is caught separately
    } catch (IOException e) {
      System.out.println("Error reading log file: " + e.getMessage());
    } catch (NumberFormatException e) {
      System.out.println("Log file does not contain a valid number.");
    }
    userList.add(account);
  }

  /** Returns the list of all users. */
  public List<UserAccount> getUsers() {
    return userList;
  }

  /** Finds a user by username, or returns null if not found. */
  public UserAccount findUser(String username) {
    for (UserAccount u : userList) {
      // FIXED: if getUsername() was null this caused NullPointerException,
      // Objects.equals handles null
      if (Objects.equals(u.getUsername(), username)) {
        return u;
      }
    }
    return null;
  }

  /** Returns the student id. */
  public String getStudentId() {
    return STUDENT_ID;
  }

  /** Represents a single user account. */
  public static class UserAccount {
    private String username;
    private String role;
    // FIXED (naming): was userID, abbreviations must be written like normal words (userId)
    private String userId;
    private double balance;
    private String tier;
    // FIXED: Integer is an object, so == compares references, not values. int is safer
    private int accessLevel;
    private String email;

    /** Creates a new user account. */
    public UserAccount(
        String username, String role, String userId,
        double balance, int accessLevel, String email) {
      this.username = username;
      this.role = role;
      this.userId = userId;
      this.balance = balance;
      this.accessLevel = accessLevel;
      this.email = email;
    }

    /** Returns the username. */
    public String getUsername() {
      return username;
    }

    /** Returns the role. */
    public String getRole() {
      return role;
    }

    /** Returns the user id. */
    public String getUserId() {
      return userId;
    }

    /** Returns the balance. */
    public double getBalance() {
      return balance;
    }

    /** Returns the tier. */
    public String getTier() {
      return tier;
    }

    /** Sets the tier. */
    public void setTier(String tier) {
      this.tier = tier;
    }

    /** Returns the access level. */
    public int getAccessLevel() {
      return accessLevel;
    }

    /** Returns the email. */
    public String getEmail() {
      return email;
    }

    @Override
    public boolean equals(Object o) {
      // FIXED: the if statements had no braces {}, which is risky when someone adds a line later
      if (this == o) {
        return true;
      }
      if (!(o instanceof UserAccount)) {
        return false;
      }
      UserAccount that = (UserAccount) o;
      // FIXED: if userId was null this caused NullPointerException, Objects.equals handles null
      return Objects.equals(userId, that.userId);
    }

    // FIXED: equals() was overridden without hashCode(), which breaks HashMap and HashSet
    @Override
    public int hashCode() {
      return Objects.hash(userId);
    }
  }
}