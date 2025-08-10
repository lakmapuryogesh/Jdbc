package in.sp.test;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;



public class Selection {
	public static void main(String[] args)throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");
		 Connection  con=DBConnection.getConnection();
		 PreparedStatement ps = con.prepareStatement("select *  from register");
         ResultSet rs =ps.executeQuery();	
         while(rs.next()) {
        	 String name1=rs.getString("name");
        	 System.out.println(name1);
        	 System.out.println(rs.getString("email"));
        	 System.out.println(rs.getString("password"));
        	 System.out.println(rs.getString("gender"));
        	 System.out.println(rs.getString("city"));
         }
         ps.close();
         
	}

}
