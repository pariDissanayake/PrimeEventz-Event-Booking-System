package PrimeEventzPKG;

public class userModel {
	
    private int id;
    private String name;
    private String email;
    private String password;
    private String telephone;
    private String address;
    private String roletype;
    private String profilePic;

    public userModel() {
        // default constructor
    }

    // Constructor with all 8 fields
    public userModel(int id, String name, String email, String password, String telephone, String address, String roletype, String profilePic) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.telephone = telephone;
        this.address = address;
        this.roletype = roletype;
        this.profilePic = profilePic;
    }

    // Constructor without profilePic (defaults to "default-avatar.jpg")
    public userModel(int id, String name, String email, String password, String telephone, String address, String roletype) {
        this(id, name, email, password, telephone, address, roletype, "default-avatar.jpg");
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getRoletype() { return roletype; }
    public void setRoletype(String roletype) { this.roletype = roletype; }

    public String getProfilePic() {
        return (profilePic == null || profilePic.trim().isEmpty()) ? "default-avatar.jpg" : profilePic;
    }

    public void setProfilePic(String profilePic) {
        this.profilePic = profilePic;
    }
}
