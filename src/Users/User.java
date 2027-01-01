package Users;

/**
 * Generic user of the food delivery platform.
 *
 * <p>This is an abstract class: a plain {@code User} is never created.
 * Every real account is a {@link Customer}, a {@link RestaurantOwner}
 * or a {@link DeliveryAgent} (inheritance).</p>
 *
 * <p>All attributes are {@code private} and are only reachable through
 * getters and setters (encapsulation). The password, in particular, has
 * no getter: it can only be checked with {@link #checkPassword(String)}
 * and changed with {@link #changePassword(String, String)}.</p>
 */
public abstract class User {

    /** Static member: shared by every user, counts all created accounts. */
    private static int totalUsers = 0;

    private final int id;
    private String name;
    private String username;
    private String email;
    private String phone;
    private String password;

    /**
     * Creates a user account and gives it the next automatic id.
     *
     * @param name     full name of the user
     * @param username unique login name
     * @param email    e-mail address
     * @param phone    phone number
     * @param password login password
     */
    protected User(String name, String username, String email, String phone, String password) {
        totalUsers++;
        this.id = totalUsers;
        this.name = name;
        this.username = username;
        this.email = email;
        this.phone = phone;
        this.password = password;
    }

    /** @return the total number of user accounts created (static member). */
    public static int getTotalUsers() {
        return totalUsers;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name.trim();
        }
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        if (username != null && !username.trim().isEmpty()) {
            this.username = username.trim();
        }
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email != null && !email.trim().isEmpty()) {
            this.email = email.trim();
        }
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        if (phone != null && !phone.trim().isEmpty()) {
            this.phone = phone.trim();
        }
    }

    /**
     * Checks a login attempt without ever exposing the stored password.
     *
     * @param password the password typed by the user
     * @return {@code true} if it matches the account password
     */
    public boolean checkPassword(String password) {
        return password != null && this.password.equals(password);
    }

    /**
     * Changes the password, but only if the current one is correct.
     *
     * @return {@code true} if the password was changed
     */
    public boolean changePassword(String currentPassword, String newPassword) {
        if (checkPassword(currentPassword) && newPassword != null && !newPassword.trim().isEmpty()) {
            this.password = newPassword;
            return true;
        }
        return false;
    }

    /** @return the role of this user, for example {@code "Customer"}. */
    public abstract String getRole();

    /**
     * Describes how this type of user interacts with the platform.
     * Each subclass defines its own behaviour, and the method is meant to
     * be called through a {@code User} reference (dynamic polymorphism).
     */
    public abstract void interactWithPlatform();

    /** Displays the information shared by every user. Subclasses extend it. */
    public void displayInfo() {
        System.out.println("ID       : " + id);
        System.out.println("Name     : " + name);
        System.out.println("Username : " + username);
        System.out.println("Role     : " + getRole());
        System.out.println("Email    : " + email);
        System.out.println("Phone    : " + phone);
    }

    @Override
    public String toString() {
        return name + " (" + getRole() + ", @" + username + ")";
    }
}
