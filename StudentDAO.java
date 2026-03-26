package placement;


import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    Connection conn = DBConnection.getConnection();

    // ─── CREATE ───────────────────────────────────────────────
    public void addStudent(Student s) {
        String sql = "INSERT INTO students (name, email, branch, cgpa, placed, company) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, s.name);
            ps.setString(2, s.email);
            ps.setString(3, s.branch);
            ps.setDouble(4, s.cgpa);
            ps.setBoolean(5, s.placed);
            ps.setString(6, s.company);
            ps.executeUpdate();
            System.out.println("✅ Student added!");
        } catch (SQLException e) {
            System.out.println("❌ Add error: " + e.getMessage());
        }
    }

    // ─── READ ALL ─────────────────────────────────────────────
    public List<Student> getAllStudents() {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM students";
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Student s   = new Student();
                s.id        = rs.getInt("id");
                s.name      = rs.getString("name");
                s.email     = rs.getString("email");
                s.branch    = rs.getString("branch");
                s.cgpa      = rs.getDouble("cgpa");
                s.placed    = rs.getBoolean("placed");
                s.company   = rs.getString("company");
                list.add(s);
            }
        } catch (SQLException e) {
            System.out.println("❌ Fetch error: " + e.getMessage());
        }
        return list;
    }

    // ─── READ BY ID ───────────────────────────────────────────
    public Student getStudentById(int id) {
        String sql = "SELECT * FROM students WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Student s = new Student();
                s.id      = rs.getInt("id");
                s.name    = rs.getString("name");
                s.email   = rs.getString("email");
                s.branch  = rs.getString("branch");
                s.cgpa    = rs.getDouble("cgpa");
                s.placed  = rs.getBoolean("placed");
                s.company = rs.getString("company");
                return s;
            }
        } catch (SQLException e) {
            System.out.println("❌ Fetch error: " + e.getMessage());
        }
        System.out.println("⚠️ No student with ID: " + id);
        return null;
    }

    // ─── UPDATE ───────────────────────────────────────────────
    public void updateStudent(int id, boolean placed, String company, double cgpa) {
        String sql = "UPDATE students SET placed = ?, company = ?, cgpa = ? WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setBoolean(1, placed);
            ps.setString(2, company);
            ps.setDouble(3, cgpa);
            ps.setInt(4, id);
            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "✅ Updated!" : "⚠️ ID not found.");
        } catch (SQLException e) {
            System.out.println("❌ Update error: " + e.getMessage());
        }
    }

    // ─── DELETE ───────────────────────────────────────────────
    public void deleteStudent(int id) {
        String sql = "DELETE FROM students WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "✅ Deleted!" : "⚠️ ID not found.");
        } catch (SQLException e) {
            System.out.println("❌ Delete error: " + e.getMessage());
        }
    }
}