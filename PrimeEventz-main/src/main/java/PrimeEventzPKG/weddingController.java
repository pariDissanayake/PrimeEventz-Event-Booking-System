package PrimeEventzPKG;

import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;
import java.sql.ResultSet;
import java.sql.Statement;

public class weddingController {
	private static boolean isSuccess;
	private static Connection con = null;
	private static Statement stmt = null;
	private static ResultSet rs = null;

	public static boolean insertdata(String package_name, double price, String services, int guest_capacity, String locations) {
	    isSuccess = false;

	    try {
	        con = DBConnection.getConnection();
	        stmt = con.createStatement();

	        // ✅ Correct table name and no need to insert ID if it's auto-increment
	        String sql = "INSERT INTO wedding_packages (package_name, price , services, guest_capacity, locations) " +
	                     "VALUES ('" + package_name + "', '" + price + "', '" + services + "', '" + guest_capacity + "', '" + locations + "')";

	        int rs = stmt.executeUpdate(sql);
	        isSuccess = (rs > 0);  // If rows are affected, it's a success

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return isSuccess;
	}
	
	public static List<WeddingModel> getById(String Id){
		
		int convertedID = Integer.parseInt(Id);
		
		ArrayList <WeddingModel> event = new ArrayList<>();
		
		try {
			con= DBConnection.getConnection();
			stmt=con.createStatement();
			
			String sql = "select * from wedding_packages id '"+convertedID+"'";
			
			rs = stmt.executeQuery(sql);
			
			while(rs.next()) {
				int id =rs.getInt(1);
				String package_name = rs.getString(2);
				double price = rs.getDouble(3);
				String services = rs.getString(4);
				int guest_capacity = rs.getInt(5);
				String locations = rs.getString(6);
				
				WeddingModel ev = new WeddingModel(id,package_name,price,services,guest_capacity,locations);
				event.add(ev);
				
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return event;
	}
	
	public static List<WeddingModel> getAllEvent(){
		
		ArrayList <WeddingModel> events = new ArrayList<>();
		
		try {
			con= DBConnection.getConnection();
			stmt=con.createStatement();
			
			String sql = "select * from wedding_packages";
			
			rs = stmt.executeQuery(sql);
			
			while(rs.next()) {
				int id =rs.getInt(1);
				String package_name = rs.getString(2);
				double price = rs.getDouble(3);
				String services = rs.getString(4);
				int guest_capacity = rs.getInt(5);
				String locations = rs.getString(6);
				
				WeddingModel ev = new WeddingModel(id,package_name,price,services,guest_capacity,locations);
				events.add(ev);
				
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return events;
	}

	public static boolean updatedata(String id,String package_name,String price,String services,String guest_capacity,String locations) {
		
		try {
			con=DBConnection.getConnection();
			stmt=con.createStatement();
			
			String sql = "UPDATE wedding_packages SET package_name='" + package_name + "', price='" + price+ 
		              "', services='" + services + "', guest_capacity='" + guest_capacity +
		             "', locations='" + locations + "' WHERE id='" + id + "'";

			
			int rs = stmt.executeUpdate(sql); 
			
			if(rs >0 ) {
				isSuccess = true;
			}
			else {
				isSuccess = false;
			}
		}
		
		catch(Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}
	
	//Delete Data
	public static boolean deletedata(String id) {
		int convID = Integer.parseInt(id);
		try {
			con=DBConnection.getConnection();
			stmt=con.createStatement();
			
			String sql = "delete from wedding_packages where id='"+convID+"'";
			int rs = stmt.executeUpdate(sql); 
			
			if(rs >0 ) {
				isSuccess = true;
			}
			else {
				isSuccess = false;
			}
		}
		
		catch(Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}

}