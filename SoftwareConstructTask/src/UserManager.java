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

  private static final String STUDENT_ID = "812573647";

  // Renamed from max_login_attempts: constants use UPPER_SNAKE_CASE (Google style).
  private static final int MAX_LOGIN_ATTEMPTS = 3;

  // Renamed from User_List: field names use lowerCamelCase (Google style).
  private final List<UserAccount> userList = new ArrayList<>();
  /**
   * Runs a small demo that creates one account and processes it.
   *
   * @param args command-line arguments (not used)
   */

  public static void main(String[] args) {
    UserManager manager = new UserManager();

    UserAccount user = new UserAccount("testUser", "ADMIN", "u1", 6000.0, 500, "test@test.com");
    System.out.println("Running code...");
    manager.processUserData(user, "config.txt");
    System.out.println("Code finished running.");
  }
  /**
   * Applies the business rules to an account and stores it in the user list.
   *
   * <p>The balance decides the tier (GOLD above 5000, SILVER above 1000). The method
   * also prints messages for the admin role, high access level and a valid email,
   * and reads a log count from the given config file.
   *
   * @param account the account to process and store
   * @param configPath path of the config file that contains the log count
   */

  public void processUserData(UserAccount account, String configPath) {
    // Renamed from process_UserData and config_Path (lowerCamelCase). Removed the unused
    // local variable Temp_Var: it was never read, so it only added clutter.

    if (account.getBalance() > 5000) {
      account.setTier("GOLD");
    } else if (account.getBalance() > 1000) {
      account.setTier("SILVER");
    }

    // Use equals() to compare String contents; == compares object references, so it
    // could be false even when both strings contain "ADMIN".
    if ("ADMIN".equals(account.getRole())) {
      System.out.println("Admin logged in.");
    }

    // getAccessLevel() returns an Integer that can be null; "== 500" would unbox it
    // and throw a NullPointerException. Objects.equals is null-safe and compares values.
    if (Objects.equals(account.getAccessLevel(), 500)) {
      System.out.println("High level access granted.");
    }

    if (account.getEmail() != null && account.getEmail().contains("@")) {
      System.out.println("Valid email format.");
    }

    // try-with-resources closes the reader automatically, even if an exception occurs,
    // so the file cannot leak. Only the expected failures are caught, each with its own
    // message; a broad catch (Exception) also hid programming errors.
    try (BufferedReader br = new BufferedReader(new FileReader(configPath))) {
      String line = br.readLine();
      if (line == null) {
        System.out.println("Log file is empty.");
      } else {
        int count = Integer.parseInt(line);
        System.out.println("Log count: " + count);
      }
    } catch (IOException e) {
      System.out.println("Error reading log file.");
    } catch (NumberFormatException e) {
      System.out.println("Log file does not contain a valid number.");
    }

    userList.add(account);
  }

  /**
   * Returns a copy of the stored accounts.
   *
   * @return a new list containing the stored accounts; changing it does not
   *     change the manager's own list
   */
  public List<UserAccount> getUsers() {
    // Return a copy so callers cannot modify the internal list (defensive copying).
    return new ArrayList<>(userList);
  }
  /**
   * Finds an account by its username.
   *
   * @param username the username to search for; if {@code null}, nothing is found
   * @return the matching account, or {@code null} if no account has that username
   */

  public UserAccount findUser(String username) {
    if (username == null) {
      return null;
    }
    for (UserAccount u : userList) {
      // Call equals() on the non-null argument: u.getUsername() may be null,
      // and calling a method on null throws a NullPointerException.
      if (username.equals(u.getUsername())) {
        return u;
      }
    }
    return null;
  }

  public String getStudentId() {
    return STUDENT_ID;
  }
  /**
   * Holds the data of one user account, such as role, balance, tier and email.
   */

  public static class UserAccount {
    private final String username;
    private final String role;

    // userId, not userID: Google style allows only one capital letter in a row.
    private final String userId;
    private final double balance;
    private String tier;
    private final Integer accessLevel;
    private final String email;
    /**
     * Creates a user account with the given data.
     *
     * @param username the login name of the user
     * @param role the role of the user, for example "ADMIN"
     * @param userId the unique identifier of the user
     * @param balance the account balance
     * @param accessLevel the access level of the user
     * @param email the email address of the user
     */

    public UserAccount(String username, String role, String userId, double balance,
                       Integer accessLevel, String email) {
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
    public boolean equals(Object o) {
      if (this == o) {
        return true;
      }
      if (!(o instanceof UserAccount)) {
        return false;
      }
      UserAccount that = (UserAccount) o;
      // Objects.equals is null-safe; userId.equals(...) threw a NullPointerException
      // when userId was null.

      return Objects.equals(userId, that.userId);
    }

    // equals() compares userId, so hashCode() must use userId too. Otherwise, equal
    // accounts get different hash codes and land in different HashMap buckets.
    @Override
    public int hashCode() {
      return Objects.hash(userId);
    }
  }
}
