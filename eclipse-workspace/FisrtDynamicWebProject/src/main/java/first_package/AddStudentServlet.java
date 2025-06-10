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

@WebServlet("/WelcomeServlet")
public class AddStudentServlet extends HttpServlet {
	protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.sendRedirect("add-student.html");
    }
    
   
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
        StudentDAO studentDAO = new StudentDAO();
        boolean success = studentDAO.addStudent(student);
        
        if (success) {
            response.sendRedirect("success.html?message=Data+successfully+stored");
        } else {
            response.sendRedirect("error.html?message=Data+not+saved");
        }
    }
}


