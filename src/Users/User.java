package Users;

public abstract class User {

    private final int id;

    private String name;

    private String email;
    private String phone;
    private String password;

    protected User(int id, String name,
                   String email, String phone, String password) {

        this.id = id;
        this.name = name;

        this.email = email;
        this.phone = phone;
        this.password = password;
    }

    public void displayInfo() {

        System.out.println("ID: " + id);
        System.out.println("Name: " + name);

        System.out.println("Email: " + email);
        System.out.println("Phone: " + phone);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }



    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public void setName(String name) {
        this.name = name;
    }



    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public boolean checkPassword(String password) {

        return password != null &&
               this.password != null &&
               this.password.equals(password);
    }
}
