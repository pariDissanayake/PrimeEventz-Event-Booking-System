package PrimeEventzPKG;



public class paymentModel {
	
	private int pid;
	private String first_name;
    private String last_name;
    private String email;
    private String cardNum;
    private String expiry_date;
    private String cvv;
	public paymentModel(int pid, String first_name, String last_name, String email, String cardNum, String expiry_date,
			String cvv) {
		
		this.pid = pid;
		this.first_name = first_name;
		this.last_name = last_name;
		this.email = email;
		this.cardNum = cardNum;
		this.expiry_date = expiry_date;
		this.cvv = cvv;
	}
	public int getPid() {
		return pid;
	}
	public void setPid(int pid) {
		this.pid = pid;
	}
	public String getFirst_name() {
		return first_name;
	}
	public void setFirst_name(String first_name) {
		this.first_name = first_name;
	}
	public String getLast_name() {
		return last_name;
	}
	public void setLast_name(String last_name) {
		this.last_name = last_name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getCardNum() {
		return cardNum;
	}
	public void setCardNum(String cardNum) {
		this.cardNum = cardNum;
	}
	public String getExpiry_date() {
		return expiry_date;
	}
	public void setExpiry_date(String expiry_date) {
		this.expiry_date = expiry_date;
	}
	public String getCvv() {
		return cvv;
	}
	public void setCvv(String cvv) {
		this.cvv = cvv;
	}
    
}