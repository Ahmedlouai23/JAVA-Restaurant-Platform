package Users;

public class RestaurantOwner extends User {
	private String restaurantName;
    public RestaurantOwner(int id, String name, String email,String phone, String password,String restaurantName) {

    	super(id, name, email, phone, password);
    	this.restaurantName=restaurantName;
    }
    public String getRestaurantName() {
        return restaurantName;
    }

    public void setRestaurantName(String restaurantName) {
        this.restaurantName = restaurantName;
    }
    @Override
    public void displayInfo() {
    	super.displayInfo();
    	System.out.println("Restaurant: " + restaurantName);
    }
}
