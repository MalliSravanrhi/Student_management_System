package first_package;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/DeleteStudentServlet")
public class DeleteStudentServlet extends HttpServlet{
	protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Delete Student</title>");
        out.println("</head>");
        out.println("<body>");
        out.println("<h1>Delete Student</h1>");
        out.println("<p>Are you sure you want to delete student with ID: " + id + "?</p>");
        out.println("<form action='DeleteStudentServlet' method='post'>");
        out.println("<input type='hidden' name='id' value='" + id + "'>");
        out.println("<input type='submit' value='Delete'>");
        out.println("</form>");
        out.println("<br><a href='DisplayStudentsServlet'>Cancel</a>");
        out.println("</body>");
        out.println("</html>");
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        StudentDAO studentDAO = new StudentDAO();
        boolean success = studentDAO.deleteStudent(id);
        
        if (success) {
            response.sendRedirect("success.html?message=Successfully+deleted");
        } else {
            response.sendRedirect("error.html?message=ID+not+found");
        }
    }
}


