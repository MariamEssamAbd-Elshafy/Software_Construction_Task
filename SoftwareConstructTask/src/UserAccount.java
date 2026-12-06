import java.util.Objects;

/**
 * Represents an individual user account with role, tier, and access metadata.
 * Architecture fix: Extracted from UserManager into a dedicated top-level
 * final class for cleaner separation of concerns and Checkstyle compliance.
 */
public final class UserAccount {

    /** Account username. */
    private final String username;

    /** User role (e.g., ADMIN). */
    private final String role;

    /** Unique user identifier. */
    private final String userID;

    /** Account monetary balance. */
    private final double balance;

    /** Assigned membership tier. */
    private String tier;

    /** Numeric access level. */
    private final Integer accessLevel;

    /** User email address. */
    private final String email;

    /**
     * Creates a new UserAccount instance.
     *
     * @param accountUsername account username
     * @param accountRole user role
     * @param accountUserID unique user ID
     * @param accountBalance initial account balance
     * @param accountAccessLevel numeric access level
     * @param accountEmail user email address
     */
    public UserAccount(
            final String accountUsername,
            final String accountRole,
            final String accountUserID,
            final double accountBalance,
            final Integer accountAccessLevel,
            final String accountEmail) {
        this.username = accountUsername;
        this.role = accountRole;
        this.userID = accountUserID;
        this.balance = accountBalance;
        this.accessLevel = accountAccessLevel;
        this.email = accountEmail;
    }

    /**
     * Returns the account username.
     *
     * @return account username
     */
    public String getUsername() {
        return username;
    }

    /**
     * Returns the user role.
     *
     * @return user role
     */
    public String getRole() {
        return role;
    }

    /**
     * Returns the unique user identifier.
     *
     * @return unique user ID
     */
    public String getUserID() {
        return userID;
    }

    /**
     * Returns the account balance.
     *
     * @return account balance
     */
    public double getBalance() {
        return balance;
    }

    /**
     * Returns the assigned membership tier.
     *
     * @return membership tier
     */
    public String getTier() {
        return tier;
    }

    /**
     * Updates the membership tier for this account.
     *
     * @param newTier membership tier to assign
     */
    public void setTier(final String newTier) {
        this.tier = newTier;
    }

    /**
     * Returns the numeric access level.
     *
     * @return numeric access level
     */
    public Integer getAccessLevel() {
        return accessLevel;
    }

    /**
     * Returns the user email address.
     *
     * @return user email address
     */
    public String getEmail() {
        return email;
    }

    /**
     * Compares this account to another object based on userID.
     * Fix (NeedBraces & NullPointerException): Added '{}' braces and used
     * Objects.equals so a null userID never throws NullPointerException.
     *
     * @param other object to compare with
     * @return true if both represent the same userID
     */
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserAccount)) {
            return false;
        }
        UserAccount that = (UserAccount) other;
        return Objects.equals(userID, that.userID);
    }

    /**
     * Returns a hash code consistent with {@link #equals(Object)}.
     * Fix (EqualsHashCode): Added missing hashCode() so UserAccount obeys
     * the equals/hashCode contract in hash-based collections.
     *
     * @return hash code derived from userID
     */
    @Override
    public int hashCode() {
        return Objects.hash(userID);
    }
}
