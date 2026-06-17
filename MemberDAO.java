import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class MemberDAO {
    public void addMember(String name, String phone, String email) throws SQLException {
        String sql = "INSERT INTO members (name, phone, email) VALUES (?, ?, ?)";
        Connection connection = DatabaseConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setString(1, name);
        statement.setString(2, phone);
        statement.setString(3, email);
        statement.executeUpdate();
        statement.close();
        connection.close();
    }

    public void updateMember(int id, String name, String phone, String email) throws SQLException {
        String sql = "UPDATE members SET name=?, phone=?, email=? WHERE id=?";
        Connection connection = DatabaseConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setString(1, name);
        statement.setString(2, phone);
        statement.setString(3, email);
        statement.setInt(4, id);
        statement.executeUpdate();
        statement.close();
        connection.close();
    }

    public void deleteMember(int id) throws SQLException {
        String sql = "DELETE FROM members WHERE id=?";
        Connection connection = DatabaseConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setInt(1, id);
        statement.executeUpdate();
        statement.close();
        connection.close();
    }

    public ArrayList<Member> getAllMembers() throws SQLException {
        ArrayList<Member> members = new ArrayList<Member>();
        String sql = "SELECT * FROM members ORDER BY name";
        Connection connection = DatabaseConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
        ResultSet resultSet = statement.executeQuery();

        while (resultSet.next()) {
            members.add(new Member(
                    resultSet.getInt("id"),
                    resultSet.getString("name"),
                    resultSet.getString("phone"),
                    resultSet.getString("email")));
        }

        resultSet.close();
        statement.close();
        connection.close();
        return members;
    }
}
