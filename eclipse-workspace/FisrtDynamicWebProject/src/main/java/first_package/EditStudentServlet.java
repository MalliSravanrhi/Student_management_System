package first_package;

import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/EditStudentServlet")
public class EditStudentServlet extends HttpServlet {
	protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        StudentDAO studentDAO = new StudentDAO();
        Student student = studentDAO.getStudentById(id);
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        String dobStr = sdf.format(student.getDob());
        
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Edit Student</title>");
        out.println("</head>");
        out.println("<body>");
        out.println("<h1>Edit Student</h1>");
        out.println("<form action='UpdateStudentServlet' method='post'>");
        out.println("<input type='hidden' name='id' value='" + student.getId() + "'>");
        out.println("<table>");
        out.println("<tr><td>Name:</td><td><input type='text' name='name' value='" + student.getName() + "' required></td></tr>");
        out.println("<tr><td>Age:</td><td><input type='number' name='age' value='" + student.getAge() + "' required></td></tr>");
        out.println("<tr><td>Date of Birth:</td><td><input type='date' name='dob' value='" + dobStr + "' required></td></tr>");
        out.println("<tr><td>Gender:</td><td>");
        out.println("<select name='gender' required>");
        out.println("<option value='Male' " + ("Male".equals(student.getGender()) ? "selected" : "") + ">Male</option>");
        out.println("<option value='Female' " + ("Female".equals(student.getGender()) ? "selected" : "") + ">Female</option>");
        out.println("<option value='Other' " + ("Other".equals(student.getGender()) ? "selected" : "") + ">Other</option>");
        out.println("</select></td></tr>");
        out.println("<tr><td colspan='2' align='center'><input type='submit' value='Update'></td></tr>");
        out.println("</table>");
        out.println("</form>");
        out.println("</body>");
        out.println("</html>");
    }
}


