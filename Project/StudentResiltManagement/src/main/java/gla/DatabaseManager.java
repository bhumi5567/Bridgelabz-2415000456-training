
package gla;

import java.sql.*;
import java.util.ArrayList;

public class DatabaseManager {

    private Connection connect() throws SQLException {
        return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/studentdb",
                "root",
                "bhumi@556677" // <-- replace with your MySQL password
        );
    }

    public void insertStudent(Student s) {
        String query = "INSERT INTO students VALUES (?, ?, ?, ?)";
        try (Connection con = connect(); PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, s.getId());
            ps.setString(2, s.getName());
            ps.setString(3, s.getCourse());
            ps.setInt(4, s.getMarks());
            ps.executeUpdate();
            System.out.println("Student added successfully!");
        } catch (SQLException e) {
            System.out.println("Error inserting student: " + e.getMessage());
        }
    }

    public ArrayList<Student> getAllStudents() {
        ArrayList<Student> list = new ArrayList<>();
        String query = "SELECT * FROM students";

        try (Connection con = connect(); Statement st = con.createStatement(); ResultSet rs = st.executeQuery(query)) {
            while (rs.next()) {
                list.add(new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("course"),
                        rs.getInt("marks")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error fetching data: " + e.getMessage());
        }
        return list;
    }

    public void updateStudent(int id, int marks) {
        String query = "UPDATE students SET marks = ? WHERE id = ?";
        try (Connection con = connect(); PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, marks);
            ps.setInt(2, id);
            ps.executeUpdate();
            System.out.println("Record updated!");
        } catch (SQLException e) {
            System.out.println("Error updating: " + e.getMessage());
        }
    }

    public void deleteStudent(int id) {
        String query = "DELETE FROM students WHERE id = ?";
        try (Connection con = connect(); PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Student deleted!");
        } catch (SQLException e) {
            System.out.println("Error deleting: " + e.getMessage());
        }
    }
}
