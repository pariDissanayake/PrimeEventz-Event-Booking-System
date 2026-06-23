package PrimeEventzPKG;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;


public class serviceController {
	
	//Connect DB
	
	private static boolean isSuccess;
	private static Connection con;
	private static Statement stmt;
	private static ResultSet rs;

	
	
	//Inserting new service provider recored in data base 
	
	public static boolean insertdata(String FullName,String Email,String Address,String PhoneNumber,String Password,String ServiceCategory, String ServiceDetails,String CreatedAt,String UpdatedAt,String IsAvailable) {
		
		boolean isSuccess = false;
		
		try {
			
			//DB connection call
			con=DBConnection.getConnection();
			stmt = con.createStatement();
			
			//SQL query
			String sql= "Insert into test values(0,'"+FullName+"' ,'"+Email+"','"+Address+"','"+PhoneNumber+"','"+Password+"','"+ServiceCategory+"','"+ServiceDetails+"','"+CreatedAt+"','"+UpdatedAt+"','"+IsAvailable+"')";
			System.out.println(sql);
			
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
	
	
	//Get byID
	//Retrieve a service provider by its service provider id
	
	public static List<serviceModel> getById(int Id){
		
		int convertedID = (Id);
		 
		ArrayList <serviceModel> event = new ArrayList<>();
		
		try {
			
			//DB connection
			con = DBConnection.getConnection();
			stmt= con.createStatement();
			
			//Query
			String sql ="select * from test where ProviderId'"+convertedID+"'";
				
			rs = stmt.executeQuery(sql);
			
			while(rs.next()) {
				
				int ProviderId = rs.getInt(1);
				String FullName = rs.getString(2);
				String Email = rs.getString(3);
				String Address = rs.getString(4);
				String PhoneNumber = rs.getString(5);
				String Password = rs.getString(6);
				String ServiceCategory = rs.getString(7);
				String ServiceDetails = rs.getString(8);
				String CreatedAt = rs.getString(9);
				String UpdatedAt = rs.getString(10);
				String IsAvailable = rs.getString(11);
				
				serviceModel em = new serviceModel(ProviderId, FullName, Email, Address, PhoneNumber, Password, ServiceCategory, ServiceDetails, CreatedAt,UpdatedAt, IsAvailable);
				event.add(em);
				
				
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		return event;
	}
	
	//Get all data
	//Retrieve all service providers records  from database
	
	public static List<serviceModel>getAllBook(){
		
		ArrayList <serviceModel> events = new ArrayList<>();
		

		try {
			
			//DB connection
			con = DBConnection.getConnection();
			stmt= con.createStatement();
			
			//Query
			String sql ="select * from test";
				
			rs = stmt.executeQuery(sql);
			
			while(rs.next()) {
				
				int ProviderId = rs.getInt(1);
				String FullName = rs.getString(2);
				String Email = rs.getString(3);
				String Address = rs.getString(4);
				String PhoneNumber = rs.getString(5);
				String Password = rs.getString(6);
				String ServiceCategory = rs.getString(7);
				String ServiceDetails = rs.getString(8);
				String CreatedAt = rs.getString(9);
				String UpdatedAt = rs.getString(10);
				String IsAvailable = rs.getString(11);
				
				serviceModel em = new serviceModel(ProviderId, FullName, Email, Address, PhoneNumber, Password, ServiceCategory, ServiceDetails, CreatedAt,UpdatedAt, IsAvailable);
				events.add(em);
				
				
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		return events;
		
		
	}
	
	//Update data
	//update an existing record in the database
	public static boolean updatedata(int ProviderId, String FullName, String Email, String Address, String PhoneNumber,String Password, String ServiceCategory, String ServiceDetails, String CreatedAt, String UpdatedAt,String IsAvailable) {
		
		try {
			//DBConnection 
			con = DBConnection.getConnection();
			stmt= con.createStatement();
			
			//SQL query
			String sql = "update test set FullName='"+FullName+"', Email='"+Email+"',Address='"+Address+"',PhoneNumber='"+PhoneNumber+"',Password='"+Password+"',ServiceCategory='"+ServiceCategory+"',CreatedAt='"+CreatedAt+"',UpdatedAt='"+UpdatedAt+"',IsAvailable='"+IsAvailable+"'"
					+ "where ProviderId ='"+ProviderId+"'";
			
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
	
	//Delete Data
	//delete a service provider from database
	
	public static boolean deletedata(int providerId) {
		
		int convID =(providerId);
		
		try {
			//DB Connection 
			con = DBConnection.getConnection();
			stmt= con.createStatement();
			String sql ="delete from test where ProviderId ='"+convID+"' ";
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
	
	
	//Check whether the given email is available
	
	public static boolean isEmailTaken(String email) {
	    boolean exists = false;
	    try {
	        con = DBConnection.getConnection();
	        stmt = con.createStatement();

	        String sql = "SELECT * FROM test WHERE email = '" + email + "'";
	        rs = stmt.executeQuery(sql);

	        if (rs.next()) {
	            exists = true; // Email is already  exists
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return exists;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	//Get by provider id
	
        public static List<serviceModel> getByProviderId(int PId){
		List <serviceModel> addProvider = new ArrayList<>();
		
		try {
			
			//DB connection
			
			con = DBConnection.getConnection();
			stmt= con.createStatement();
			
			
			
			//Query
			String sql ="select * from test where ProviderId = '"+PId+"'";
				
			rs = stmt.executeQuery(sql);
			
			while(rs.next()) {
				
				int ProviderId = rs.getInt(1);
				String FullName = rs.getString(2);
				String Email = rs.getString(3);
				String Address = rs.getString(4);
				String PhoneNumber = rs.getString(5);
				String Password = rs.getString(6);
				String ServiceCategory = rs.getString(7);
				String ServiceDetails = rs.getString(8);
				String CreatedAt = rs.getString(9);
				String UpdatedAt = rs.getString(10);
				String IsAvailable = rs.getString(11);
				
				//Debug output
				System.out.println("ProviderId :" +ProviderId);
				System.out.println("FullName :" +FullName);
				System.out.println("Email :" +Email);
				System.out.println("Address :" +Address);
				System.out.println("PhoneNumber :" +PhoneNumber);
				System.out.println("Password :" +Password);
				System.out.println("ServiceCategory :" +ServiceCategory);
				System.out.println("ServiceDetails :" +ServiceDetails);
				System.out.println("CreatedAt :" +CreatedAt);
				System.out.println("UpdatedAt :" +UpdatedAt);
				System.out.println("IsAvailable :" +IsAvailable);
				
				serviceModel um = new serviceModel(ProviderId, FullName, Email, Address, PhoneNumber, Password, ServiceCategory, ServiceDetails, CreatedAt,UpdatedAt, IsAvailable);
				addProvider.add(um);
				
				
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		return addProvider;
	}
        
        
        
        
        //provider login
        public static boolean validate(String Email , String Password) {
        	
        	try {
        		
        		con = DBConnection.getConnection();
    			stmt= con.createStatement();
    			
    			String sql = "Select * from test where Email ='"+Email+"' and Password ='"+Password+"'";
    			
    			
    			rs = stmt.executeQuery(sql);
    			if(rs.next()) {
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
	
        
        //Login
        public static  List<serviceModel> getserviceProvider(String Email){
        
        	List<serviceModel> providers = new ArrayList<>();
        	
        	try {
        		
        		con = DBConnection.getConnection();
    			stmt= con.createStatement();
        		String sql = "Select * From test where Email ='"+ Email+"'";
        		rs = stmt.executeQuery(sql);
        		
        		while(rs.next()) {
        			
        			int ProviderId = rs.getInt(1);
    				String FullName = rs.getString(2);
    				String Email1 = rs.getString(3);
    				String Address = rs.getString(4);
    				String PhoneNumber = rs.getString(5);
    				String Password = rs.getString(6);
    				String ServiceCategory = rs.getString(7);
    				String ServiceDetails = rs.getString(8);
    				String CreatedAt = rs.getString(9);
    				String UpdatedAt = rs.getString(10);
    				String IsAvailable = rs.getString(11);
    				
    				serviceModel svp = new serviceModel(ProviderId, FullName, Email1, Address, PhoneNumber, Password, ServiceCategory, ServiceDetails, CreatedAt,UpdatedAt,IsAvailable);
    				
    				providers.add(svp);
    				System.out.println(ProviderId);
        			
        		}
        		
        		
        	}catch(Exception e){
        		
        		e.printStackTrace();
        		
        	}
        	
        	
        	return providers;
        }
        
}