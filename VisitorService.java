import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VisitorService {

    public boolean addVisitor(Visitor v) {
        String query = "INSERT INTO visitors (visitor_name, student_name, phone, purpose) VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, v.getVisitorName());
            ps.setString(2, v.getStudentName());
            ps.setString(3, v.getPhone());
            ps.setString(4, v.getPurpose());

            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("Error adding visitor: " + e.getMessage());
            return false;
        }
    }

    public Visitor searchVisitorByName(String visitorName) {
        String query = "SELECT * FROM visitors WHERE visitor_name = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, visitorName);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Visitor(
                        rs.getString("visitor_name"),
                        rs.getString("student_name"),
                        rs.getString("phone"),
                        rs.getString("purpose")
                );
            }

        } catch (Exception e) {
            System.out.println("Error searching visitor: " + e.getMessage());
        }
        return null;
    }

    public List<Visitor> getAllVisitors() {
        List<Visitor> visitors = new ArrayList<>();
        String query = "SELECT * FROM visitors";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                visitors.add(new Visitor(
                        rs.getString("visitor_name"),
                        rs.getString("student_name"),
                        rs.getString("phone"),
                        rs.getString("purpose")
                ));
            }

        } catch (Exception e) {
            System.out.println("Error retrieving logs: " + e.getMessage());
        }
        return visitors;
    }
}
