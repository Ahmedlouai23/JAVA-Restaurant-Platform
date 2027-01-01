package Users;

public abstract class User {

    private static int totalUsers = 0;

    private final int id;
    private String name;
    private String username;
    private String email;
    private String phone;
    private String password;

    protected User(String name, String username, String email, String phone, String password) {
        totalUsers++;
        this.id = totalUsers;
        this.name = name;
        this.username = username;
        this.email = email;
        this.phone = phone;
        this.password = password;
    }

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

    public boolean checkPassword(String password) {
        return password != null && this.password.equals(password);
    }

    public boolean changePassword(String currentPassword, String newPassword) {
        if (checkPassword(currentPassword) && newPassword != null && !newPassword.trim().isEmpty()) {
            this.password = newPassword;
            return true;
        }
        return false;
    }

    public abstract String getRole();

    public abstract void interactWithPlatform();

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
