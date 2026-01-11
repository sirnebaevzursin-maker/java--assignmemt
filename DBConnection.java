import java.sql.*;
public class DBConnection {
    public static void main(String[] args) {
        String url = "jdbc:postgresql://localhost:5432/oop";
        String user = "postgres";
        String password = "1234";

        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            String insertSql = "INSERT INTO student (full_name, email) VALUES (?, ?)";
            PreparedStatement insertSt = conn.prepareStatement(insertSql);
            insertSt.setString(1, "Arman Ibragimov");
            insertSt.setString(2, "arman@mail.kz");
            insertSt.executeUpdate();
            System.out.println("information added!");

            String selectSql = "SELECT * FROM student";
            Statement selectSt = conn.createStatement();
            ResultSet rs = selectSt.executeQuery(selectSql);
            while (rs.next()) {
                System.out.println("Student: " + rs.getString("full_name"));
            }

            String updateSql = "UPDATE student SET email = ? WHERE full_name = ?";
            PreparedStatement updateSt = conn.prepareStatement(updateSql);
            updateSt.setString(1, "new_email@mail.kz");
            updateSt.setString(2, "Arman Ibragimov");
            updateSt.executeUpdate();

            // String deleteSql = "DELETE FROM student WHERE full_name = ?";
            // PreparedStatement deleteSt = conn.prepareStatement(deleteSql);
            // deleteSt.setString(1, "Arman Ibragimov");
            // deleteSt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}