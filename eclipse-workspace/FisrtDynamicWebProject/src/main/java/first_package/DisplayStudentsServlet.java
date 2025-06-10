package first_package;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/DisplayStudentsServlet")
public class DisplayStudentsServlet extends HttpServlet {
	protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        StudentDAO studentDAO = new StudentDAO();
        List<Student> students = studentDAO.getAllStudents();
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Display Students</title>");
        out.println("<style>");
        out.println("table { width: 100%; border-collapse: collapse; }");
        out.println("table, th, td { border: 1px solid black; }");
        out.println("th, td { padding: 8px; text-align: left; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<h1>Student List</h1>");
        out.println("<table>");
        out.println("<tr><th>ID</th><th>Name</th><th>Age</th><th>Date of Birth</th><th>Gender</th><th>Actions</th></tr>");
        for (Student student : students) {
            out.println("<tr>");
            out.println("<td>" + student.getId() + "</td>");
            out.println("<td>" + student.getName() + "</td>");
            out.println("<td>" + student.getAge() + "</td>");
            out.println("<td>" + student.getDob() + "</td>");
            out.println("<td>" + student.getGender() + "</td>");
            out.println("<td><a href='EditStudentServlet?id=" + student.getId() + "'>Edit</a> | ");
            out.println("<a href='DeleteStudentServlet?id=" + student.getId() + "'>Delete</a></td>");
            out.println("</tr>");
        }
        out.println("</table>");
        out.println("<br><a href='welcome.html'>Back to Welcome Page</a>");
        out.println("</body>");
        out.println("</html>");
    }
}

