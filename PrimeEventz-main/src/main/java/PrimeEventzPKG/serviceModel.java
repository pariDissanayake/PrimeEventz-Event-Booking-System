package PrimeEventzPKG;

public class serviceModel {
	private int ProviderId;
	private String FullName;
	private String Email;
	private String Address;
	private String PhoneNumber;
	private String Password;
	private String ServiceCategory;
	private String ServiceDetails;
	private String CreatedAt;
	private String UpdatedAt;
	private String IsAvailable;
	
	public serviceModel(int providerId, String fullName, String email, String address, String phoneNumber,String password, String serviceCategory, String serviceDetails, String createdAt, String updatedAt,String isAvailable) {
		
		super();
		ProviderId = providerId;
		FullName = fullName;
		Email = email;
		Address = address;
		PhoneNumber = phoneNumber;
		Password = password;
		ServiceCategory = serviceCategory;
		ServiceDetails = serviceDetails;
		CreatedAt = createdAt;
		UpdatedAt = updatedAt;
		IsAvailable = isAvailable;
	}

	public int getProviderId() {
		return ProviderId;
	}

	public void setProviderId(int providerId) {
		ProviderId = providerId;
	}

	public String getFullName() {
		return FullName;
	}

	public void setFullName(String fullName) {
		FullName = fullName;
	}

	public String getEmail() {
		return Email;
	}

	public void setEmail(String email) {
		Email = email;
	}

	public String getAddress() {
		return Address;
	}

	public void setAddress(String address) {
		Address = address;
	}

	public String getPhoneNumber() {
		return PhoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		PhoneNumber = phoneNumber;
	}

	public String getPassword() {
		return Password;
	}

	public void setPassword(String password) {
		Password = password;
	}

	public String getServiceCategory() {
		return ServiceCategory;
	}

	public void setServiceCategory(String serviceCategory) {
		ServiceCategory = serviceCategory;
	}

	public String getServiceDetails() {
		return ServiceDetails;
	}

	public void setServiceDetails(String serviceDetails) {
		ServiceDetails = serviceDetails;
	}

	public String getCreatedAt() {
		return CreatedAt;
	}

	public void setCreatedAt(String createdAt) {
		CreatedAt = createdAt;
	}

	public String getUpdatedAt() {
		return UpdatedAt;
	}

	public void setUpdatedAt(String updatedAt) {
		UpdatedAt = updatedAt;
	}

	public String getIsAvailable() {
		return IsAvailable;
	}

	public void setIsAvailable(String isAvailable) {
		IsAvailable = isAvailable;
	}
	
	
	
	

}
