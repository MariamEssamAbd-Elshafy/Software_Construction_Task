// CHECKSTYLE.OFF: PackageDeclaration
// Problem: Starter file is in default package (src/UserManager.java) to preserve repo structure.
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
  private static final String STUDENT_ID = "809678690";

  // Problem: Checkstyle ConstantName violation (was max_login_attempts) and unused dead code.

  // Problem: Magic numbers were hardcoded in processUserData; extracted to named constants.
  private static final double GOLD_TIER_THRESHOLD = 5000.0;
  private static final double SILVER_TIER_THRESHOLD = 1000.0;
  private static final int HIGH_ACCESS_LEVEL = 500;

  // Problem: Checkstyle MemberName/GoogleNonConstantFieldName violation (was User_List).
  private final List<UserAccount> userList = new ArrayList<>();

  /**
   * Entry point for running UserManager sample processing.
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
   * Processes a user account's tier, role, access level, email, and log file.
   *
   * @param account the user account to process
   * @param configPath path to the log count configuration file
   */
  // Problem: MethodName/ParameterName violations (was process_UserData, config_Path).
  public void processUserData(UserAccount account, String configPath) {
    // Problem: Missing null check on account could cause a NullPointerException.
    if (account == null) {
      throw new IllegalArgumentException("Account cannot be null.");
    }

    // Problem: Unused local variable (Temp_Var = 0) removed (dead code + LocalVariableName).

    // Problem: Missing braces, magic numbers (5000, 1000), and missing else branch (null tier).
    if (account.getBalance() > GOLD_TIER_THRESHOLD) {
      account.setTier("GOLD");
    } else if (account.getBalance() > SILVER_TIER_THRESHOLD) {
      account.setTier("SILVER");
    } else {
      account.setTier("STANDARD");
    }

    // Problem: String comparison pitfall — '==' compares references instead of content.
    if ("ADMIN".equals(account.getRole())) {
      System.out.println("Admin logged in.");
    }

    // Problem: Auto-unboxing pitfall — unboxing a null Integer throws NullPointerException.
    if (account.getAccessLevel() != null && account.getAccessLevel() == HIGH_ACCESS_LEVEL) {
      System.out.println("High level access granted.");
    }

    // Problem: Missing null check on email could cause a NullPointerException.
    if (account.getEmail() != null && account.getEmail().contains("@")) {
      System.out.println("Valid email format.");
    }

    // Problem: Resource leak (BufferedReader never closed), missing null checks,
    // and catching overly broad Exception while discarding error details.
    if (configPath != null) {
      try (BufferedReader br = new BufferedReader(new FileReader(configPath))) {
        String line = br.readLine();
        if (line != null) {
          int count = Integer.parseInt(line.trim());
          System.out.println("Log count: " + count);
        }
      } catch (IOException | NumberFormatException e) {
        System.err.println("Error reading log file: " + e.getMessage());
      }
    }

    userList.add(account);
  }

  // Problem: Encapsulation leak — returning mutable internal list allowed external modification.
  public List<UserAccount> getUsers() {
    return Collections.unmodifiableList(userList);
  }

  /**
   * Finds a user account by username.
   *
   * @param username the username to search for
   * @return the matching UserAccount, or null if not found
   */
  public UserAccount findUser(String username) {
    for (UserAccount u : userList) {
      // Problem: Potential NullPointerException if u.getUsername() is null.
      if (Objects.equals(u.getUsername(), username)) {
        return u;
      }
    }
    return null;
  }

  public String getStudentId() {
    return STUDENT_ID;
  }

  /**
   * Represents a user account with credentials, balance, tier, and contact details.
   */
  public static class UserAccount {
    // Problem: Fields assigned only in the constructor were not marked final.
    private final String username;
    private final String role;
    // Problem: AbbreviationAsWordInName violation — avoid consecutive capitals (was userID).
    private final String userId;
    private final double balance;
    private String tier;
    private final Integer accessLevel;
    private final String email;

    /**
     * Constructs a new UserAccount.
     *
     * @param username the user's login name
     * @param role the user's role
     * @param userId the unique user identifier
     * @param balance the account balance
     * @param accessLevel the numeric access level
     * @param email the user's email address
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

    // Problem: AbbreviationAsWordInName / GoogleMethodName violation (was getUserID).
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
      // Problem: Missing braces and potential NPE on userId.equals(that.userId).
      if (this == o) {
        return true;
      }
      if (!(o instanceof UserAccount)) {
        return false;
      }
      UserAccount that = (UserAccount) o;
      return Objects.equals(userId, that.userId);
    }

    // Problem: Overriding equals() without hashCode() violates the equals/hashCode contract.
    @Override
    public int hashCode() {
      return Objects.hash(userId);
    }
  }
}