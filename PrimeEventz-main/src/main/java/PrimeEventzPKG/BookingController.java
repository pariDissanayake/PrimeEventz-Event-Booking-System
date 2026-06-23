package PrimeEventzPKG;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class BookingController {
	
	//connect DB
	private static boolean isSuccess;
	private static Connection con = null;
	private static Statement stmt = null;
	private static ResultSet rs = null;
	
	//Inserting a new booking record into the database
	public static boolean insertdata(int user_id,String event_type,String venue,int  no_of_guests,String requested_date,String requested_time,String  budget_range,String special_requests,String payment_status,String booking_date,String services) {
		
		boolean isSuccess = false;
		
		
		//DB Connection call
		try {
			con = DBConnection.getConnection();
			stmt = con.createStatement();
			
			
			//SQL Query
			String sql = "Insert into bookings values(0,"+user_id+",'"+event_type+"','"+venue+"',"+no_of_guests+",'"+requested_date+"','"+requested_time+"','"+budget_range+"','"+special_requests+"','"+payment_status+"','"+booking_date+"','"+services+"')";
			int rs = stmt.executeUpdate(sql);
			
			if(rs > 0) {
				isSuccess = true;
				
			}
			else {
				isSuccess = false;
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		return isSuccess;
	}
	
	// Retrieves a list of bookings made by a specific user
	//GetByUserId
	public static List<BookingModel> getByUserId(int uid){
		List <BookingModel> userBookings = new ArrayList<>();
		
		try {
			//DBConnection
			con = DBConnection.getConnection();
			stmt = con.createStatement();
			
			//query
			String sql = "select  * from bookings where user_id = '"+uid+"' ";
			rs = stmt.executeQuery(sql);
			
			//// Process result set
			while(rs.next()) {
				int booking_id = rs.getInt(1);
				int user_id  = rs.getInt(2);
				String event_type =rs.getString(3);
				String venue = rs.getString(4);
				int  no_of_guests = rs.getInt(5);
				String requested_date = rs.getString(6);
				String requested_time = rs.getString(7);
				String  budget_range = rs.getString(8);
				String special_requests = rs.getString(9);
				String payment_status = rs.getString(10);
				String booking_date = rs.getString(11);
				String services = rs.getString(12);
				
				BookingModel bm = new BookingModel(booking_id,user_id,event_type,venue,no_of_guests,requested_date,requested_time,budget_range,special_requests,payment_status,booking_date,services);
				userBookings.add(bm);
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return userBookings;
	}
	

	//Retrieves a booking by its booking ID.
	public static List<BookingModel> getById(int ID){
		int convertedID = (ID);
			
		ArrayList <BookingModel> booking = new ArrayList<>();
		
		try {
			//DBConnection
			con = DBConnection.getConnection();
			stmt = con.createStatement();
			
			//query
			String sql = "select  * from bookings where booking_id '"+convertedID+"'";
			rs = stmt.executeQuery(sql);
			
			while(rs.next()) {
				int booking_id = rs.getInt(1);
				int user_id  = rs.getInt(2);
				String event_type =rs.getString(3);
				String venue = rs.getString(4);
				int  no_of_guests = rs.getInt(5);
				String requested_date = rs.getString(6);
				String requested_time = rs.getString(7);
				String  budget_range = rs.getString(8);
				String special_requests = rs.getString(9);
				String payment_status = rs.getString(10);
				String booking_date = rs.getString(11);
				String services = rs.getString(12);
				
				BookingModel bm = new BookingModel(booking_id,user_id,event_type,venue,no_of_guests,requested_date,requested_time,budget_range,special_requests,payment_status,booking_date,services);
				booking.add(bm);
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return booking;
	}
	

	//Retrieves all booking records from the database
	public static List<BookingModel> getAllBooking(){
		List <BookingModel> bookings = new ArrayList<>();
		
		try {
			//DBConnection
			con = DBConnection.getConnection();
			stmt = con.createStatement();
			
			//query
			String sql = "select  * from  bookings";
			rs = stmt.executeQuery(sql);
			
			while(rs.next()) {
				int booking_id = rs.getInt(1);
				int user_id  = rs.getInt(2);
				String event_type =rs.getString(3);
				String venue = rs.getString(4);
				int  no_of_guests = rs.getInt(5);
				String requested_date = rs.getString(6);
				String requested_time = rs.getString(7);
				String  budget_range = rs.getString(8);
				String special_requests = rs.getString(9);
				String payment_status = rs.getString(10);
				String booking_date = rs.getString(11);
				String services = rs.getString(12);
				
				
				BookingModel bm = new BookingModel(booking_id,user_id,event_type,venue,no_of_guests,requested_date,requested_time,budget_range,special_requests,payment_status,booking_date,services);
				bookings.add(bm);
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return bookings;
		
	}
	
	//Updates an existing booking record in the database
	public static boolean updatedata(int booking_id ,int user_id,String event_type,String venue,int  number_of_guests, String requested_date,String requested_time,String  budget_range,String special_requests,String payment_status,String booking_date ,String services) {
		try {
			//DBConnection
			con = DBConnection.getConnection();
			stmt = con.createStatement();
			
			
			//SQL Query
			String sql = "update bookings set user_id ="+user_id+", event_type = '"+event_type+"' ,venue = '"+venue+"', number_of_guests = "+number_of_guests+",requested_date = '"+requested_date+"',requested_time = '"+requested_time+"',budget_range = '"+budget_range+"',special_requests = '"+special_requests+"',payment_status = '"+payment_status+"',booking_date = '"+booking_date+"',services = '"+services+"' " 
				+"where booking_id='"+booking_id+"'";
			
			int rs = stmt.executeUpdate(sql);
			
			if(rs > 0) {
				isSuccess = true;
				
			}
			else {
				isSuccess = false;
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		return isSuccess;
	}
	
	//Deletes a booking record from the database
	public static boolean deletedata(int booking_id ) {
		int convID =(booking_id);
		
		//DBConnection
		try {
			con = DBConnection.getConnection();
			stmt = con.createStatement();
			String sql = "delete from bookings where booking_id='"+convID+"'";
			int rs = stmt.executeUpdate(sql);
			
			if(rs > 0) {
				isSuccess = true;
			}
			
			else {
				isSuccess = false;
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}
	
	
	
	// Checks whether the given date and time are available for booking
	public static boolean isValidTime(String requested_date,String requested_time) {
		
		boolean isValid=true;
		
		try {
			
			con = DBConnection.getConnection();
			stmt = con.createStatement();
			String sql = "select * from bookings where requested_date ='"+requested_date+"' and requested_time = '"+requested_time+"'   ";
			rs = stmt.executeQuery(sql);
			
			
			
			if(rs.next()) {
				 // Time slot already booked
				isValid = false;
			}
			
			
		}catch(Exception e) {
			e.getStackTrace();
		}
		
		return isValid;
		
	}
	
	
	
}