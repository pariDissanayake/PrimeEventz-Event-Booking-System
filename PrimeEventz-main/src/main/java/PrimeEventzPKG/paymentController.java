package PrimeEventzPKG;

import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;
import java.sql.ResultSet;
import java.sql.Statement;

public class paymentController {
	private static boolean isSuccess;
	private static Connection con = null;
	private static Statement stmt = null;
	private static ResultSet rs = null;

	public static boolean insertdata(String first_name, String last_name, String email, String cardNum, String expiry_date, String cvv) {
	    isSuccess = false;

	    try {
	        con = DBConnection.getConnection();
	        stmt = con.createStatement();

	        // ✅ Correct table name and no need to insert ID if it's auto-increment
	        String sql = "INSERT INTO payments (first_name, last_name , email, cardNum, expiry_date, cvv) " +
	                     "VALUES ('" + first_name + "', '" + last_name + "', '" + email + "', '" + cardNum + "', '" + expiry_date + "','" + cvv + "')";

	        int rs = stmt.executeUpdate(sql);
//	        isSuccess = (rs > 0);  // If rows are affected, it's a success
	        
	        if(rs >0) {
	        	isSuccess = true;
	        }else {
	        	isSuccess = false;
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return isSuccess;
	}
	public static List<paymentModel> getById(String paymentId){
		
		int convertedID = Integer.parseInt(paymentId);
		
		ArrayList <paymentModel> payments = new ArrayList<>();
		
		try {
			con= DBConnection.getConnection();
			stmt=con.createStatement();
			
			String sql = "select * from payments where pid =  '"+convertedID+"'";
			
			rs = stmt.executeQuery(sql);
			
			while(rs.next()) {
				int pid =rs.getInt(1);
				String first_name = rs.getString(2);
				String last_name = rs.getString(3);
				String email = rs.getString(4);
				String cardNum = rs.getString(5);
				String expiry_date = rs.getString(6);
				String cvv = rs.getString(7);

				
				paymentModel pay = new paymentModel(pid,first_name,last_name,email,cardNum,expiry_date,cvv);
				payments.add(pay);
				
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return payments;
	}
	
	public static List<paymentModel> getAllpayment(){
		
		ArrayList <paymentModel> payment = new ArrayList<>();
		
		try {
			con= DBConnection.getConnection();
			stmt=con.createStatement();
			
			String sql = "select * from payments";
			
			rs = stmt.executeQuery(sql);
			
			while(rs.next()) {
				int pid =rs.getInt(1);
				String first_name = rs.getString(2);
				String last_name = rs.getString(3);
				String email = rs.getString(4);
				String cardNum = rs.getString(5);
				String expiry_date = rs.getString(6);
				String cvv = rs.getString(7);

				
				paymentModel pay = new paymentModel(pid,first_name,last_name,email,cardNum,expiry_date,cvv);
				payment.add(pay);
				
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return payment;
	}
}