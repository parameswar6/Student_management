import java.sql.*;

public class StudentDAO {

    // INSERT
    public void addStudent(Student s) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO students (name, roll_no, branch, year) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, s.getName());
            ps.setString(2, s.getRollNo());
            ps.setString(3, s.getBranch());
            ps.setInt(4, s.getYear());

            ps.executeUpdate();
            System.out.println("Student added successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // READ
    public void viewStudents() {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM students";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println(
                    rs.getInt("student_id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getString("roll_no") + " | " +
                    rs.getString("branch") + " | " +
                    rs.getInt("year")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // UPDATE
    public void updateBranch(String rollNo, String newBranch) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "UPDATE students SET branch=? WHERE roll_no=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, newBranch);
            ps.setString(2, rollNo);

            ps.executeUpdate();
            System.out.println("Student updated");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public void deleteStudent(String rollNo) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "DELETE FROM students WHERE roll_no=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, rollNo);
            ps.executeUpdate();
            System.out.println("Student deleted");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
