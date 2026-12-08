// CHECKSTYLE.OFF: PackageDeclaration
// Problem: The starter file is in the default package
// to preserve repository structure.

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

  // FIX 1: Fatma Rabea's ID, Practical 5, Thursday.
  private static final String STUDENT_ID = "812575097";

  // FIX 2: Compile the email pattern once instead of creating it repeatedly.
  private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

  // FIX 3: Follow Java naming conventions (camelCase).
  // FIX 4: Added final to prevent reassignment of the List reference
  private final List<UserAccount> userList = new ArrayList<>();

  /**
   * Runs the user manager application.
   *
   * @param args command-line arguments
   */
  public static void main(String[] args) {
    UserManager manager = new UserManager();
    UserAccount user = new UserAccount(
                "testUser", "ADMIN", "u1", 6000.0, 500, "test@test.com");

    System.out.println("Running code...");

    // FIX 5: Renamed process_UserData to processUserData
    // to follow Java method naming conventions.
    manager.processUserData(user, "config.txt");
    System.out.println("Code finished running.");
  }

  /**
   * Processes user data and reads the log count from a configuration file.
   *
   * @param account the account to process
   * @param configPath the configuration file path
   */
  public void processUserData(UserAccount account, String configPath) {

    // FIX 6 : Prevent processing a null account.
    if (account == null) {
      throw new IllegalArgumentException("Account cannot be null.");
    }

    // FIX 7 : Validate inputs before processing them.
    Objects.requireNonNull(configPath, "Configuration path cannot be null.");

    // FIX 8: Use equals() instead of == when comparing Strings.
    // This compares String contents rather than object references.
    // Putting the constant first also prevents NullPointerException.
    if ("ADMIN".equals(account.getRole())) {
      System.out.println("Admin logged in.");
    }

    // FIX 9: Added an else block to assign STANDARD tier
    // when the balance is 1000 or less.
    if (account.getBalance() > 5000) {
      account.setTier("GOLD");
    } else if (account.getBalance() > 1000) {
      account.setTier("SILVER");
    } else {
      account.setTier("STANDARD");
    }

    // FIX 10: Use Objects.equals() for null-safe Integer comparison.
    if (Objects.equals(account.getAccessLevel(), 500)) {
      System.out.println("High level access granted.");
    }

    // FIX 11: Validate the email using the compiled regular expression.
    if (account.getEmail() != null
                && EMAIL_PATTERN.matcher(account.getEmail()).matches()) {
      System.out.println("Valid email format.");
    } else {
      System.out.println("Invalid email format.");
    }

    // FIX 12: Use try-with-resources to automatically close
    // BufferedReader after reading the file.
    // FIX 13: Use Files.newBufferedReader() and Path.of()
    // with UTF-8 encoding for modern file handling.
    try (BufferedReader reader = Files.newBufferedReader(
                Path.of(configPath), StandardCharsets.UTF_8)) {
      String line = reader.readLine();

      // FIX 14: Handle empty configuration files.
      // readLine() returns null if the file is empty.
      if (line == null) {
        System.out.println("Configuration file is empty.");
      } else {
        // FIX 15: Use trim() to remove leading and trailing spaces
        // before parsing the number.
        int count = Integer.parseInt(line.trim());
        // FIX 16: Log counts must not be negative.
        if (count < 0) {
          System.out.println(
                            "Invalid configuration: Log count cannot be negative."
          );
        } else {
          System.out.println("Log count: " + count);
        }
      }

      // FIX 17: Catch IOException separately instead of catching
      // all exceptions with a generic Exception.
    } catch (IOException e) {
      System.out.println("Error reading log file: " + e.getMessage());

      // FIX 18: Handle invalid numeric input separately.
    } catch (NumberFormatException e) {
      System.out.println("Invalid log count in configuration file.");
    }

    // FIX 19: Prevent adding duplicate accounts.
    // equals() compares accounts using their user IDs.
    if (!userList.contains(account)) {
      userList.add(account);
    }
  }

  /**
   * Returns an unmodifiable view of the user list.
   *
   * @return an unmodifiable list of users
   */
  public List<UserAccount> getUsers() {
    // FIX 20: Return an unmodifiable view to prevent external
    // code from adding or removing elements from the internal List.
    return Collections.unmodifiableList(new ArrayList<>(userList));
  }

  /**
   * Finds a user by username.
   *
   * @param username the username to search for
   * @return the matching user, or null if no user is found
   */
  public UserAccount findUser(String username) {
    // FIX 21: Follow camelCase naming conventions
    // and use Objects.equals() for null-safe comparison.
    for (UserAccount user : userList) {
      if (Objects.equals(user.getUsername(), username)) {
        return user;
      }
    }
    return null;
  }

  /**
   * Returns the student ID associated with this submission.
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

    // FIX 22: Added final to fields that should not change
    // after the UserAccount object is created.
    private final String username;
    private final String role;

    // FIX 23: Renamed userID to userId to follow camelCase.
    private final String userId;
    private final double balance;

    // tier remains non-final because its value can be updated.
    private String tier;
    private final Integer accessLevel;
    private final String email;

    /**
     * Creates a user account.
     *
     * @param username the username
     * @param role the user's role
     * @param userId the unique user ID
     * @param balance the account balance
     * @param accessLevel the user's access level
     * @param email the user's email address
     */
    public UserAccount(
                String username,
                String role,
                String userId,
                double balance,
                Integer accessLevel,
                String email) {

      // FIX 24: Ensure required fields are not null.
      this.username = Objects.requireNonNull(username, "Username cannot be null.");
      this.role = Objects.requireNonNull(role, "Role cannot be null.");
      this.userId = Objects.requireNonNull(userId, "User ID cannot be null.");
      // FIX 25: Reject negative, infinite, and NaN balances.
      if (!Double.isFinite(balance) || balance < 0) {
        throw new IllegalArgumentException("Balance must be a valid non-negative number.");
      }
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
    // FIX 26: Renamed getUserID() to getUserId()
    // to match the updated field name and naming conventions.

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
    /**
     * Compares two UserAccount objects based on their user IDs.
     *
     * @param object the object to compare
     * @return true if both accounts have the same user ID
     */
    // FIX 27: Improved equals() to use Objects.equals()
    // and avoid NullPointerException when comparing user IDs.

    @Override
        public boolean equals(Object object) {
      if (this == object) {
        return true;
      }
      if (!(object instanceof UserAccount)) {
        return false;
      }
      UserAccount that = (UserAccount) object;
      return Objects.equals(userId, that.userId);
    }
    // FIX 28: Added hashCode() because equals() is overridden.
    // Both methods use userId to maintain the Java contract.

    @Override
        public int hashCode() {
      return Objects.hash(userId);
    }
  }
}