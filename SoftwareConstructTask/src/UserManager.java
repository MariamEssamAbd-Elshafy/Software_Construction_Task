import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;

/**
 * Manages user accounts, access levels, and system logs.
 *
 * <p>Every fix applied to the original faulty version is explained by a
 * comment that starts with PROBLEM and says what was wrong.
 */
public final class UserManager {
    /**
     * Student id required by the assignment.
     *
     * <p>PROBLEM: the constant held a placeholder id instead of the real
     * student id. FIXED: the value is the real student id.
     */
    private static final String STUDENT_ID = "808601390";

    /**
     * Number of login attempts an account is allowed before it is locked.
     *
     * <p>PROBLEM: the constant was named {@code max_login_attempts}, which
     * is not a constant name. FIXED: renamed to {@code MAX_LOGIN_ATTEMPTS}.
     */
    private static final int MAX_LOGIN_ATTEMPTS = 3;

    /**
     * Balance from which an account is promoted to the gold tier.
     *
     * <p>PROBLEM: 5000 was a magic number inside the method. FIXED: it is a
     * named constant.
     */
    private static final BigDecimal GOLD_THRESHOLD = new BigDecimal("5000");

    /**
     * Balance from which an account is promoted to the silver tier.
     *
     * <p>PROBLEM: 1000 was a magic number inside the method. FIXED: it is a
     * named constant.
     */
    private static final BigDecimal SILVER_THRESHOLD = new BigDecimal("1000");

    /**
     * Access level that is treated as high level access.
     *
     * <p>PROBLEM: 500 was a magic number inside the method. FIXED: it is a
     * named constant.
     */
    private static final int HIGH_ACCESS_LEVEL = 500;

    /**
     * Role name of an administrator.
     *
     * <p>PROBLEM: the role was compared against the literal "ADMIN" in the
     * method. FIXED: the value is a named constant.
     */
    private static final String ADMIN_ROLE = "ADMIN";

    /**
     * Shape used to check that an e-mail address looks valid.
     *
     * <p>PROBLEM: the original code accepted any string that contains an
     * at sign, for example "a@b". FIXED: a real pattern is used instead.
     */
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");

    /**
     * Balance used by the demo account created in {@link #main(String[])}.
     *
     * <p>PROBLEM: 6000.0 was a magic number inside the method. FIXED: it is
     * a named constant.
     */
    private static final BigDecimal DEMO_BALANCE = new BigDecimal("6000.00");

    /**
     * All accounts handled by this manager.
     *
     * <p>PROBLEM: the field was named {@code User_List}, so it did not
     * follow the field naming convention, and it was not final although it
     * is never reassigned. FIXED: renamed to {@code userList} and made
     * final.
     */
    private final List<UserAccount> userList = new ArrayList<>();

    /**
     * Runs the demo that is shipped with the exercise.
     *
     * @param args command line arguments, not used
     */
    public static void main(final String[] args) {
        UserManager manager = new UserManager();
        UserAccount user = new UserAccount("testUser", ADMIN_ROLE, "u1",
                DEMO_BALANCE, HIGH_ACCESS_LEVEL, "test@test.com");

        System.out.println("Running code...");
        manager.processUserData(user, "config.txt");
        System.out.println("Code finished running.");
    }

    /**
     * Applies the tier, access and log rules to one account and registers
     * it in the manager.
     *
     * <p>PROBLEM: the method was named {@code process_UserData} and its
     * parameter {@code config_Path}; both broke the naming convention.
     * FIXED: renamed to {@code processUserData} and {@code configPath}.
     *
     * @param account the account to process
     * @param configPath path of the file that stores the log entry count
     */
    public void processUserData(final UserAccount account,
            final String configPath) {
        // PROBLEM: an unused local variable Temp_Var was declared and never
        // read, and its name broke the naming convention. FIXED: removed.

        updateTier(account);

        // PROBLEM: the role was compared with ==, which compares object
        // references and only works by accident for interned literals.
        // FIXED: use the value comparison of equals, and put the constant
        // first so a null role cannot throw a NullPointerException.
        if (ADMIN_ROLE.equals(account.getRole())) {
            System.out.println("Admin logged in.");
        }

        if (account.getAccessLevel() == HIGH_ACCESS_LEVEL) {
            System.out.println("High level access granted.");
        }

        if (hasValidEmail(account)) {
            System.out.println("Valid email format.");
        }

        // PROBLEM: the log file was read with a BufferedReader that was
        // never closed (resource leak) and the whole block was wrapped in a
        // catch (Exception) that hid every error. FIXED: the read moved to
        // readLogCount, which closes the reader and catches only the two
        // exceptions that can really happen.
        int logCount = readLogCount(configPath);
        if (logCount >= 0) {
            System.out.println("Log count: " + logCount);
        }

        userList.add(account);
    }

    /**
     * Sets the tier of the account from its balance.
     *
     * <p>PROBLEM: the if statements had no braces and the balance was a
     * double, which cannot represent money exactly. FIXED: braces were
     * added and the balance is a BigDecimal.
     *
     * @param account the account to update
     */
    private static void updateTier(final UserAccount account) {
        BigDecimal balance = account.getBalance();
        if (balance.compareTo(GOLD_THRESHOLD) > 0) {
            account.setTier(UserAccount.TIER_GOLD);
        } else if (balance.compareTo(SILVER_THRESHOLD) > 0) {
            account.setTier(UserAccount.TIER_SILVER);
        }
    }

    /**
     * Tells whether the e-mail address of the account looks valid.
     *
     * @param account the account to check
     * @return true when the address has the expected shape
     */
    private static boolean hasValidEmail(final UserAccount account) {
        String email = account.getEmail();
        return email != null && EMAIL_PATTERN.matcher(email).matches();
    }

    /**
     * Reads the number of log entries stored in the given file.
     *
     * @param configPath path of the file that stores the log entry count
     * @return the number of entries, or -1 when the file cannot be read
     */
    private static int readLogCount(final String configPath) {
        try (BufferedReader reader =
                new BufferedReader(new FileReader(configPath))) {
            String line = reader.readLine();
            if (line == null || line.trim().isEmpty()) {
                System.out.println("Log file is empty.");
                return -1;
            }
            return Integer.parseInt(line.trim());
        } catch (IOException e) {
            System.out.println("Error reading log file: " + e.getMessage());
            return -1;
        } catch (NumberFormatException e) {
            System.out.println(
                    "Log file does not contain a number: " + e.getMessage());
            return -1;
        }
    }

    /**
     * Gets the accounts handled by this manager.
     *
     * <p>PROBLEM: the method returned the internal list itself, so any
     * caller could change the state of the manager. FIXED: it returns a
     * read only view of the list.
     *
     * @return a read only view of the registered accounts
     */
    public List<UserAccount> getUsers() {
        return Collections.unmodifiableList(userList);
    }

    /**
     * Finds an account by its user name.
     *
     * @param username the user name to look for
     * @return the matching account, or null when no account matches
     */
    public UserAccount findUser(final String username) {
        for (UserAccount account : userList) {
            if (account.getUsername().equals(username)) {
                return account;
            }
        }
        return null;
    }

    /**
     * Gets the student id required by the assignment.
     *
     * @return the student id
     */
    public String getStudentId() {
        return STUDENT_ID;
    }

    /**
     * A single user account with its access data.
     */
    public static final class UserAccount {
        /**
         * Tier of an account that did not reach a balance threshold.
         *
         * <p>PROBLEM: the tier stayed null for such accounts, so
         * {@code getTier()} could return null. FIXED: the field starts at
         * this tier.
         */
        public static final String TIER_STANDARD = "STANDARD";

        /** Tier of an account above the silver threshold. */
        public static final String TIER_SILVER = "SILVER";

        /** Tier of an account above the gold threshold. */
        public static final String TIER_GOLD = "GOLD";

        /** Login name of the account. */
        private final String username;

        /** Role of the account, for example ADMIN. */
        private final String role;

        /**
         * Unique id of the account.
         *
         * <p>PROBLEM: the field was named {@code userID}, which breaks the
         * naming convention. FIXED: renamed to {@code userId}.
         */
        private final String userId;

        /**
         * Balance of the account.
         *
         * <p>PROBLEM: the balance was a double, which cannot represent
         * money exactly. FIXED: the balance is a BigDecimal.
         */
        private final BigDecimal balance;

        /**
         * Access level of the account.
         *
         * <p>PROBLEM: the field was an Integer object although the value is
         * never null, so unboxing could throw a NullPointerException.
         * FIXED: the field is a primitive int.
         */
        private final int accessLevel;

        /** E-mail address of the account. */
        private final String email;

        /** Tier of the account, never null. */
        private String tier = TIER_STANDARD;

        /**
         * Creates an account.
         *
         * <p>PROBLEM: the constructor parameters had the same names as the
         * fields, which hides the fields, and the parameter list was on one
         * line that was too long. FIXED: the parameters are renamed and the
         * list is wrapped.
         *
         * @param aUsername login name of the account
         * @param aRole role of the account
         * @param aUserId unique id of the account
         * @param aBalance balance of the account
         * @param anAccessLevel access level of the account
         * @param anEmail e-mail address of the account
         */
        public UserAccount(final String aUsername, final String aRole,
                final String aUserId, final BigDecimal aBalance,
                final int anAccessLevel, final String anEmail) {
            this.username = aUsername;
            this.role = aRole;
            this.userId = aUserId;
            this.balance = aBalance;
            this.accessLevel = anAccessLevel;
            this.email = anEmail;
        }

        /**
         * Gets the login name of the account.
         *
         * @return the login name
         */
        public String getUsername() {
            return username;
        }

        /**
         * Gets the role of the account.
         *
         * @return the role
         */
        public String getRole() {
            return role;
        }

        /**
         * Gets the unique id of the account.
         *
         * @return the unique id
         */
        public String getUserId() {
            return userId;
        }

        /**
         * Gets the balance of the account.
         *
         * @return the balance
         */
        public BigDecimal getBalance() {
            return balance;
        }

        /**
         * Gets the tier of the account.
         *
         * @return the tier, never null
         */
        public String getTier() {
            return tier;
        }

        /**
         * Sets the tier of the account.
         *
         * @param aTier the new tier
         */
        public void setTier(final String aTier) {
            this.tier = aTier;
        }

        /**
         * Gets the access level of the account.
         *
         * @return the access level
         */
        public int getAccessLevel() {
            return accessLevel;
        }

        /**
         * Gets the e-mail address of the account.
         *
         * @return the e-mail address
         */
        public String getEmail() {
            return email;
        }

        /**
         * Compares this account with another object.
         *
         * <p>PROBLEM: the original method called {@code userID.equals},
         * which throws a NullPointerException when the id is null, and it
         * did not check the argument for null. FIXED: the ids are compared
         * with Objects.equals, which accepts null.
         *
         * @param o the object to compare with
         * @return true when both objects describe the same account
         */
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            UserAccount that = (UserAccount) o;
            return Objects.equals(userId, that.userId);
        }

        /**
         * Gets the hash code of the account.
         *
         * <p>PROBLEM: the original class overrode equals without
         * overriding hashCode, which breaks the contract of the two
         * methods. FIXED: hashCode is derived from the same field as
         * equals.
         *
         * @return the hash code of the account
         */
        @Override
        public int hashCode() {
            return Objects.hash(userId);
        }
    }
}
