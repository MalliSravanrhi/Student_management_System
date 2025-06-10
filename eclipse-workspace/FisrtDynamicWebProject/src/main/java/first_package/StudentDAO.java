package first_package;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
	public boolean addStudent(Student student) {
        String sql = "INSERT INTO students (name, age, dob, gender) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, student.getName());
            stmt.setInt(2, student.getAge());
            stmt.setDate(3, new java.sql.Date(student.getDob().getTime()));
            stmt.setString(4, student.getGender());
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM students";
        try (Connection conn = DBUtil.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {
               
               while (rs.next()) {
                   Student student = new Student();
                   student.setId(rs.getInt("id"));
                   student.setName(rs.getString("name"));
                   student.setAge(rs.getInt("age"));
                   student.setDob(rs.getDate("dob"));
                   student.setGender(rs.getString("gender"));
                   
                   students.add(student);
               }
           } catch (SQLException e) {
               e.printStackTrace();
           }
           return students;
       }
       
       public Student getStudentById(int id) {
           String sql = "SELECT * FROM students WHERE id = ?";
           Student student = null;
           try (Connection conn = DBUtil.getConnection();
                   PreparedStatement stmt = conn.prepareStatement(sql)) {
                  
                  stmt.setInt(1, id);
                  ResultSet rs = stmt.executeQuery();
                  
                  if (rs.next()) {
                      student = new Student();
                      student.setId(rs.getInt("id"));
                      student.setName(rs.getString("name"));
                      student.setAge(rs.getInt("age"));
                      student.setDob(rs.getDate("dob"));
                      student.setGender(rs.getString("gender"));
                  }
              } catch (SQLException e) {
                  e.printStackTrace();
              }
              return student;
          }
          
          public boolean updateStudent(Student student) {
              String sql = "UPDATE students SET name=?, age=?, dob=?, gender=? WHERE id=?";
              try (Connection conn = DBUtil.getConnection();
                      PreparedStatement stmt = conn.prepareStatement(sql)) {
                     
                     stmt.setString(1, student.getName());
                     stmt.setInt(2, student.getAge());
                     stmt.setDate(3, new java.sql.Date(student.getDob().getTime()));
                     stmt.setString(4, student.getGender());
                     stmt.setInt(5, student.getId());
                     
                     return stmt.executeUpdate() > 0;
                 } catch (SQLException e) {
                     e.printStackTrace();
                     return false;
                 }
             }
             
             public boolean deleteStudent(int id) {
                 String sql = "DELETE FROM students WHERE id=?";
                 
                 try (Connection conn = DBUtil.getConnection();
                      PreparedStatement stmt = conn.prepareStatement(sql)) {
                     
                     stmt.setInt(1, id);
                     return stmt.executeUpdate() > 0;
                 } catch (SQLException e) {
                     e.printStackTrace();
                     return false;
                 }
             }
         }


