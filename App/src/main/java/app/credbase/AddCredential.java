package app.credbase;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@WebServlet("/AddCredential")
public class AddCredential extends HttpServlet {
	private static String driver = "com.mysql.cj.jdbc.Driver";
	private static String url = "jdbc:mysql://localhost:3306/credbase";
	private static String username = "root";
	private static String password = "[Your DB Password]";
    PreparedStatement ps = null;
    Connection con = null;
    PrintWriter pw = null;
	
	public void init() {
		try {
	           Class.forName(driver);
	           con = DriverManager.getConnection(url, username, password);
			}
			catch(Exception e) {
				e.printStackTrace();
			}
	}
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		response.setContentType("text/html");
		pw = response.getWriter();
		
		String site_name = request.getParameter("sitename");
		String user_name = request.getParameter("username");
		String password = request.getParameter("password");
		
		//check for empty field value
		if(site_name == null || user_name == null || password == null) {
			if(site_name == null) {
			    pw.println("<script type=\"text/javascript\">"); 
				pw.println("alert('site name field cannot be empty, Please enter value');"); 
				pw.println("location='add_credentials.jsp';"); 
				pw.println("</script>"); 
			}else if(user_name == null) {
			    pw.println("<script type=\"text/javascript\">"); 
				pw.println("alert('username field cannot be empty, Please enter value');"); 
				pw.println("location='add_credentials.jsp';"); 
				pw.println("</script>"); 
			}else {
			    pw.println("<script type=\"text/javascript\">"); 
				pw.println("alert('password field cannot be empty, Please enter value');"); 
				pw.println("location='add_credentials.jsp';"); 
				pw.println("</script>"); 
			}
		}else {
			//check for the length of fields
			int sitename_length = site_name.length();
			int username_length = user_name.length();
			int password_length = password.length();
			
			if((sitename_length < 5 || sitename_length > 20) || (username_length < 5 || username_length > 20) || (password_length < 5 ||password_length > 15)) {
				if(sitename_length < 5 || sitename_length > 20) {
					if(sitename_length < 5) {
					    pw.println("<script type=\"text/javascript\">"); 
						pw.println("alert('site name field value cannot be less than 5 characters');"); 
						pw.println("location='add_credentials.jsp';"); 
						pw.println("</script>");
					}else {
					    pw.println("<script type=\"text/javascript\">"); 
						pw.println("alert('site name field value cannot be more than 20 characters');"); 
						pw.println("location='add_credentials.jsp';"); 
						pw.println("</script>");						
					}
				}else if(username_length < 5 || username_length > 20) {
					if(username_length < 5) {
					    pw.println("<script type=\"text/javascript\">"); 
						pw.println("alert('site name field value cannot be less than 5 characters');"); 
						pw.println("location='add_credentials.jsp';"); 
						pw.println("</script>");						
					}else {
					    pw.println("<script type=\"text/javascript\">"); 
						pw.println("alert('site name field value cannot be more than 20 characters');"); 
						pw.println("location='add_credentials.jsp';"); 
						pw.println("</script>");						
					}
				}else {
					if(password_length < 5) {
					    pw.println("<script type=\"text/javascript\">"); 
						pw.println("alert('site name field value cannot be less than 5 characters');"); 
						pw.println("location='add_credentials.jsp';"); 
						pw.println("</script>");						
					}else {
					    pw.println("<script type=\"text/javascript\">"); 
						pw.println("alert('site name field value cannot be more than 15 characters');"); 
						pw.println("location='add_credentials.jsp';"); 
						pw.println("</script>");										
					}
				}
			}else {
				
				//find entry for user
				 HttpSession session = request.getSession(true);
				 String username = (String) session.getAttribute("username");
				 
				 //search for userid in user table
				 int user_id = search_user_id(username);
				 
				 //add new entry for user
				 boolean entryAdded = add_entry(site_name, user_name, password, user_id);
				 if(!entryAdded) {
					    pw.println("<script type=\"text/javascript\">"); 
						pw.println("alert('something went wrong while adding new entry, Please try again!');"); 
						pw.println("location='add_credentials.jsp';"); 
						pw.println("</script>");	
				 }else {
					    pw.println("<script type=\"text/javascript\">"); 
						pw.println("alert('entry added successfully..!');"); 
						pw.println("location='add_credentials.jsp';"); 
						pw.println("</script>");	
				 }
			}
		}
	}
	
	
	private int search_user_id(String username) {
		int  userid = 0;
		try {
			ps = con.prepareStatement("select user_id from user where username = ?;");
			ps.setString(1, username);
			ResultSet rs = ps.executeQuery();
			if(rs.next()) {
				userid = rs.getInt("user_id");
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return userid;
	}
	
	private boolean add_entry(String sitename, String user_name, String password, int userid) {
		boolean flag = false;
		try {
			ps = con.prepareStatement("insert into credentials(sitename, username, credential1, user_id) values(?,?,?,?);");
			ps.setString(1, sitename);
			ps.setString(2, user_name);
			ps.setString(3, password);
			ps.setInt(4, userid);
			ps.executeUpdate();
			flag = true;
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return flag;
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}
	
	public void destory() {
		try {
			ps.close();
			con.close();
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}

}
