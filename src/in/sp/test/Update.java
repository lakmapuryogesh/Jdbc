package in.sp.test;

import java.sql.Connection;

import java.sql.PreparedStatement;

public class Update {
     public static void main(String[] args) throws Exception {
    	 String city1="Hyd";
    	 String email1="lakmapur@gmail.com";
    	 Class.forName("com.mysql.cj.jdbc.Driver");
    	 Connection  con=DBConnection.getConnection();
    	 String sql = "UPDATE register SET name = ?, password = ? WHERE email = ?";
    	 PreparedStatement ps = con.prepareStatement(sql);

    	 ps.setString(1, "Yogitha");
    	 ps.setString(2, "yogitha@123");
    	 ps.setString(3, "lakmapur@gmail.com"); // ✅ email treated as string

    	 ps.executeUpdate();
         int count=ps.executeUpdate();
         if(count>0) {
        	 System.out.println("Updated Successfully");
         }else {
        	 System.out.println("Updation failed");
         }
         con.close();
     }

}
