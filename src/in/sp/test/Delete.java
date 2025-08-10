package in.sp.test;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class Delete {
	public static void main(String[] args) throws Exception{
		String email1="Vinitha";
		Class.forName("com.mysql.cj.jdbc.Driver");
		 Connection  con=DBConnection.getConnection();
		 PreparedStatement ps = con.prepareStatement("delete from register where name=?");
		 ps.setString(1,email1);
		 int count=ps.executeUpdate();
		 if(count>0) {
			 System.out.println("deletion success");
		 }else {
			 System.out.println("deletion failed");
		 }
		 
	}

}
