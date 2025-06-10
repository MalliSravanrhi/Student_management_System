package demoservlet;

import java.io.IOException;


import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/login")
public class LoginServlet extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
	{
		String user = req.getParameter("username");
		String pswd = req.getParameter("password");
		if("sravanthi@c39".equals(pswd) && "Sravanthi".equals(user))
		{
			RequestDispatcher dispatcher= req.getRequestDispatcher("home.html");
			
			dispatcher.forward(req, resp);			
		}
		else
		{
			System.out.println("Invalid Username and password");
		}
		
		
	}
}


