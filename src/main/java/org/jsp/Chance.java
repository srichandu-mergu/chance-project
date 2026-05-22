package org.jsp;


import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/login")
public class Chance extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		PrintWriter out =resp.getWriter();
		
		String name=req.getParameter("name");
		
		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			String url="jdbc:mysql://localhost:3306/usertable";
			String userName="root";
			String password="root";
			
			Connection con = DriverManager.getConnection(url,userName,password);
			
			PreparedStatement statement=con.prepareStatement("INSERT INTO userdata VALUES(?) ");
			statement.setString(1, name);
			statement.execute();
			con.close();
			
			
		}catch(Exception e) {
			e.printStackTrace();
		}
	out.println("data inserted sucesfully");
		
	}
}
    

