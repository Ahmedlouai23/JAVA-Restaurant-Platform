package Users;

public class DeliveryAgent extends User {
	private String vehicle;
	private boolean available;
    public DeliveryAgent(int id, String name, String email,String phone, String password,String vehicle) {

    	super(id, name, email, phone, password);
    	this.vehicle=vehicle;
    	this.available=true;
    }
    public String getVehicle() {
        return vehicle;
    }

    public void setVehicle(String vehicle) {
        this.vehicle = vehicle;
    }
    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
    @Override
    public void displayInfo() {
    	super.displayInfo();
    	System.out.println("Vehicle: " + vehicle);
    	System.out.println("Available: " + available);
    }
}
