package softwareconstructtask;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

/**
 * Manages user accounts, access levels, and system logs.
 */
public class UserManager {

  private static final String STUDENT_ID = "811932246";

  // Fixed: Removed the unused constant because it was never referenced.
  // Fixed: Renamed the variable and made the reference final because it is not reassigned.
  private final List<UserAccount> userList = new ArrayList<>();

  /**
   * Runs the application and processes a sample user account.
   *
   * @param args command-line arguments
   */
  public static void main(String[] args) {
    UserManager manager = new UserManager();
    UserAccount user = new UserAccount(
        "testUser", "ADMIN", "u1", 6000.0, 500, "test@test.com");

    System.out.println("Running code...");

    // Fixed: Updated the method call to match the corrected camelCase method name.
    manager.processUserData(user, "config.txt");

    System.out.println("Code finished running.");
  }

  /**
   * Processes user data, updates the account tier, and reads the configuration file.
   *
   * @param account the user account to process
   * @param configPath the path to the configuration file
   */
  public void processUserData(UserAccount account, String configPath) {

    // Fixed: Removed an unused local variable that was never used in the method.

    // Fixed: Added braces to follow Checkstyle rules.
    if (account.getBalance() > 5000) {
      account.setTier("GOLD");
    } else if (account.getBalance() > 1000) {
      account.setTier("SILVER");
    }

    // Fixed: Replaced == with equals() because == compares references, not String contents.
    if ("ADMIN".equals(account.getRole())) {
      System.out.println("Admin logged in.");
    }

    // Fixed: Used equals() to compare Integer values instead of object references.
    if (Integer.valueOf(500).equals(account.getAccessLevel())) {
      System.out.println("High level access granted.");
    }

    // Fixed: Added a null check to prevent NullPointerException when the email is null.
    if (account.getEmail() != null && account.getEmail().contains("@")) {
      System.out.println("Valid email format.");
    }


    // Fixed: Used try-with-resources to automatically close the file after reading.
    try (BufferedReader br = new BufferedReader(new FileReader(configPath))) {
      String line = br.readLine();
      int count = Integer.parseInt(line);
      System.out.println("Log count: " + count);
      // Fixed: Added a null check to prevent an error when the email is null.
    } catch (java.io.IOException e) {
      System.out.println("Error reading log file.");
    } catch (NumberFormatException e) {
      System.out.println("Invalid log count in config file.");
    }

    // Fixed: Updated the list name to follow camelCase naming convention.
    userList.add(account);
  }

  public List<UserAccount> getUsers() {
    // Fixed: Return a copy to protect the internal user list from external changes.
    return new ArrayList<>(userList);
  }

  /**
   * Finds a user account by username.
   *
   * @param username the username to search for
   * @return the matching user account, or null if no user is found
   */
  public UserAccount findUser(String username) {
    // Fixed: Used null-safe comparison to prevent NullPointerException.
    for (UserAccount u : userList) {
      if (java.util.Objects.equals(u.getUsername(), username)) {
        return u;
      }
    }
    return null;
  }

  public String getStudentId() {
    return STUDENT_ID;
  }

  /**
   * Represents a user account and stores its personal and access information.
   */
  public static class UserAccount {
    private String username;
    private String role;

    // Fixed: Renamed userID to userId to follow camelCase naming convention.
    private String userId;

    private double balance;
    private String tier;
    private Integer accessLevel;
    private String email;

    /**
     * Creates a user account with the supplied information.
     *
     * @param username the account username
     * @param role the user's role
     * @param userId the unique user identifier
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
      this.username = username;
      this.role = role;

      // Fixed: Renamed the userID parameter to userId to follow camelCase naming convention.
      this.userId = userId;
      this.balance = balance;
      this.accessLevel = accessLevel;
      this.email = email;
    }

    // Fixed: Formatted getter and setter methods with proper braces and line breaks.
    public String getUsername() {
      return username;
    }

    public String getRole() {
      return role;
    }

    // Fixed: Renamed the getter to getUserId to follow camelCase naming convention.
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

      // Fixed: Used null-safe comparison to prevent NullPointerException.
      return java.util.Objects.equals(userId, that.userId);
    }

    // Fixed: Added hashCode() to maintain consistency with the equals() method.
    @Override
    public int hashCode() {
      return java.util.Objects.hash(userId);
    }
  }
}