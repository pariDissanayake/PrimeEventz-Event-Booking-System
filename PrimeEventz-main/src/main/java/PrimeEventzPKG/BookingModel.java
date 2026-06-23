package PrimeEventzPKG;



public class BookingModel {
	private int booking_id ;
	private int user_id ;
	private String event_type;
	private String venue ;
	private int  no_of_guests ;
	private String requested_date;
	private String requested_time;
	private String  budget_range;
	private String special_requests;
	private String payment_status;
	private String booking_date;
	private String services;
	
	public BookingModel(int booking_id, int user_id, String event_type, String venue, int no_of_guests,
			String requested_date,String requested_time, String budget_range, String special_requests,
			String payment_status, String booking_date, String services) {
		super();
		this.booking_id = booking_id;
		this.user_id = user_id;
		this.event_type = event_type;
		this.venue = venue;
		this.no_of_guests = no_of_guests;
		this.requested_date = requested_date;
		this.requested_time = requested_time;
		this.budget_range = budget_range;
		this.special_requests = special_requests;
		this.payment_status = payment_status;
		this.booking_date = booking_date;
		this.services = services;
	}

	public int getBooking_id() {
		return booking_id;
	}

	public void setBooking_id(int booking_id) {
		this.booking_id = booking_id;
	}

	public int getUser_id() {
		return user_id;
	}

	public void setUser_id(int user_id) {
		this.user_id = user_id;
	}


	public String getEvent_type() {
		return event_type;
	}

	public void setEvent_type(String event_type) {
		this.event_type = event_type;
	}
	
	public String getVenue() {
		return venue;
	}

	public void setVenue(String venue) {
		this.venue = venue;
	}

	public int getNo_of_guests() {
		return no_of_guests;
	}

	public void setNo_of_guests(int no_of_guests) {
		this.no_of_guests = no_of_guests;
	}

	public String getRequested_date() {
		return requested_date;
	}

	public void setRequested_date(String requested_date) {
		this.requested_date = requested_date;
	}

	public String getRequested_time() {
		return requested_time;
	}

	public void setRequested_time(String requested_time) {
		this.requested_time = requested_time;
	}

	public String getBudget_range() {
		return budget_range;
	}

	public void setBudget_range(String budget_range) {
		this.budget_range = budget_range;
	}

	public String getSpecial_requests() {
		return special_requests;
	}

	public void setSpecial_requests(String special_requests) {
		this.special_requests = special_requests;
	}

	public String getPayment_status() {
		return payment_status;
	}

	public void setPayment_status(String payment_status) {
		this.payment_status = payment_status;
	}

	public String getBooking_date() {
		return booking_date;
	}

	public void setBooking_date(String booking_date) {
		this.booking_date = booking_date;
	}

	public String getServices() {
		return services;
	}

	public void setServices(String services) {
		this.services = services;
	}
	
	
	
	
}
