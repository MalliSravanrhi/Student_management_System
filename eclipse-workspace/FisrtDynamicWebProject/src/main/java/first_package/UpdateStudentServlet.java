package first_package;

import java.io.IOException;
import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/UpdateStudentServlet")
public class UpdateStudentServlet extends HttpServlet {
	    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
	            throws ServletException, IOException {
	        int id = Integer.parseInt(request.getParameter("id"));
	        String name = request.getParameter("name");
	        int age = Integer.parseInt(request.getParameter("age"));
	        String dobStr = request.getParameter("dob");
	        String gender = request.getParameter("gender");
	        
	        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
	        java.util.Date dob = null;
	        try {
	            dob = sdf.parse(dobStr);
	        } catch (ParseException e) {
	            e.printStackTrace();
	        }
	        
	        Student student = new Student();
	        student.setId(id);
	        
	        StudentDAO studentDAO = new StudentDAO();
	        boolean success = studentDAO.updateStudent(student);
	        if (success) {
	            response.sendRedirect("success.html?message=Successfully+updated");
	        } else {
	            response.sendRedirect("error.html?message=Update+failed");
	        }
	    }
	}


