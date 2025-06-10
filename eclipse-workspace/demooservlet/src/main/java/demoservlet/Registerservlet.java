package demoservlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class Registerservlet  extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		ServletContext context = req.getServletContext();
		String name = req.getParameter("name");
		String age = req.getParameter("age");
		int ages = Integer.parseInt(age);
	Service s1 = new Service();
	int res = s1.save(name,ages);
	if(res!=0)
	{
		PrintWriter pr= resp.getWriter();
		pr.print("DATA GOT SAVED");
	}
	
	}

}
