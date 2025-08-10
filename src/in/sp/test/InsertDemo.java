package in.sp.test;


import java.sql.Connection;

import java.sql.PreparedStatement;

public class InsertDemo {
           public static void main(String[] args)throws Exception {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection  con=DBConnection.getConnection();
		    
			PreparedStatement ps =con.prepareStatement("insert into register values('Vinitha','Bachewar@gmail.com','vinitha@123','female','Hyd')");
           int i = ps.executeUpdate();
           if(i>0) {
        	   System.out.println("success");
           }else {
        	   System.out.println("fail");
           }
           con.close();
           }
}
