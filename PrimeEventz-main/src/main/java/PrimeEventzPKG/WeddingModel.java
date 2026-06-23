package PrimeEventzPKG;

	public class WeddingModel {
	    
	    private int id;
	    private String package_name;
	    private double price;
	    private String services;
	    private int guest_capacity;
	    private String locations;
	
	    // Constructor to initialize the model with values
	    public WeddingModel(int id,String package_name, double price, String services,
	                      int guest_capacity, String locations) {
	    	this.id = id;
	        this.package_name = package_name;
	        this.price = price;
	        this.services = services;
	        this.guest_capacity = guest_capacity;
	        this.locations = locations;
	    }
	
	    // Getters and Setters
	    public int getId() {
	        return id;
	    }
	
	    public void setId(int id) {
	        this.id = id;
	    }
	
	    public String getPackage_name() {
	        return package_name;
	    }
	
	    public void setPackage_name(String package_name) {
	        this.package_name = package_name;
	    }
	
	    public double getPrice() {
	        return price;
	    }
	
	    public void setPrice(double price) {
	        this.price = price;
	    }
	
	
	    public String getServices() {
	        return services;
	    }
	
	    public void setServices(String services) {
	        this.services = services;
	    }
	
	    public int getGuest_capacity() {
	        return guest_capacity;
	    }
	
	    public void setGuest_capacity(int guest_capacity) {
	        this.guest_capacity = guest_capacity;
	    }
	
	    public String getLocations() {
	        return locations;
	    }
	
	    public void setLocations(String locations) {
	        this.locations = locations;
	    }
	}