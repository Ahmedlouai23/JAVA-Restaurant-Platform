package Users;

public class Costumer extends User {
	private String address;
    public Costumer(int id, String name, String email,String phone, String password,String address) {
    	
    	super(id, name, email, phone, password);
    	this.address=address;
    }
    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
    @Override
    public void displayInfo() {
    	super.displayInfo();
    	System.out.println("Address: " + address);
    }
}
