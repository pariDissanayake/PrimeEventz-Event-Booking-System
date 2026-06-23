package PrimeEventzPKG;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;


public class userController {
	
	private static boolean isSuccess;
	private static Connection con=null;
	private static Statement stmt=null;
	private static ResultSet rs=null;
	
	//insert data part
	public static boolean insertdata(String name,String email,String password,String telephone,String address,String roletype){
		
		isSuccess=false;
		
		try {
			//connection Establish
			con=DBConnection.getConnection();
			stmt=con.createStatement();
			
			// SQL INSERT statement (roletype hardcoded ='user')
			String sql = "INSERT INTO users (name, email, password, telephone, address, roletype, profile_pic) VALUES ('"+name+"', '"+email+"', '"+password+"', '"+telephone+"', '"+address+"', 'user', 'default.jpg')";

			//checking insertion success or not
			int rs=stmt.executeUpdate(sql);
			if(rs>0){
				isSuccess=true;
			}
			else {
				isSuccess=false;
			}
			
		} catch (Exception e) {
			
			e.printStackTrace();
			
		}
		return isSuccess;
	}
	
	
	
	//display data part
	
	public static List<userModel> getById(String Id) {
		
		//convert id to int convertedID;
	    int convertedID = Integer.parseInt(Id);
	    
	    //created arraylist to store users
	    ArrayList<userModel> user = new ArrayList<>();
	    
	    
	    
	    try {
	        con = DBConnection.getConnection();
	        stmt = con.createStatement();
	        
	        //select query data to specific id
	        String sql = "SELECT * FROM users WHERE id = '" + convertedID + "'";
	        rs = stmt.executeQuery(sql);

	        // Extract data from result set
	        while (rs.next()) {
	            int id = rs.getInt(1);
	            String name = rs.getString(2);
	            String email = rs.getString(3);
	            String password = rs.getString(4);
	            String telephone = rs.getString(5);
	            String address = rs.getString(6);
	            String roletype = rs.getString(7);
	            String profilePic = rs.getString(8); 
	            
	            
	            userModel us = new userModel(id, name, email, password, telephone, address, roletype, profilePic);
	            user.add(us);
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return user;
	}
	
	//get all users 
	
		public static List<userModel> getAllUser(){
			ArrayList <userModel> users = new ArrayList<>();
			try {
				con = DBConnection.getConnection();
				stmt=con.createStatement();
				
				String sql="Select * from users";
				
				rs=stmt.executeQuery(sql);
				
				while(rs.next()){
					int id =rs.getInt(1);
					String name=rs.getString(2);
					String email=rs.getString(3);
					String password=rs.getString(4);
					String telephone=rs.getString(5);
					String address=rs.getString(6);
					String roletype=rs.getString(7);
					String profilePic = rs.getString(8);
					userModel us=new userModel(id, name, email, password, telephone, address, roletype, profilePic);
					users.add(us);
					
				}
				
			} catch (Exception e) {
				e.printStackTrace(); 
			}
			return users;
		}
		
		
		
		//email validation 
		
		public static boolean isEmailTaken(String email) {
		    boolean exists = false;
		    try {
		        con = DBConnection.getConnection();
		        stmt = con.createStatement();

		        String sql = "SELECT * FROM users WHERE email = '" + email + "'";
		        rs = stmt.executeQuery(sql);

		        if (rs.next()) {
		            exists = true; // Email exists
		        }

		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		    return exists;
		}

	
	
}
