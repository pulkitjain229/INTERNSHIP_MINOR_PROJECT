import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class BookDAO {
    public void addBook(String title, String author, String category, int copies) throws SQLException {
        String sql = "INSERT INTO books (title, author, category, total_copies, available_copies) VALUES (?, ?, ?, ?, ?)";
        Connection connection = DatabaseConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setString(1, title);
        statement.setString(2, author);
        statement.setString(3, category);
        statement.setInt(4, copies);
        statement.setInt(5, copies);
        statement.executeUpdate();
        statement.close();
        connection.close();
    }

    public void updateBook(int id, String title, String author, String category, int totalCopies, int availableCopies) throws SQLException {
        String sql = "UPDATE books SET title=?, author=?, category=?, total_copies=?, available_copies=? WHERE id=?";
        Connection connection = DatabaseConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setString(1, title);
        statement.setString(2, author);
        statement.setString(3, category);
        statement.setInt(4, totalCopies);
        statement.setInt(5, availableCopies);
        statement.setInt(6, id);
        statement.executeUpdate();
        statement.close();
        connection.close();
    }

    public void deleteBook(int id) throws SQLException {
        String sql = "DELETE FROM books WHERE id=?";
        Connection connection = DatabaseConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setInt(1, id);
        statement.executeUpdate();
        statement.close();
        connection.close();
    }

    public ArrayList<Book> getAllBooks() throws SQLException {
        ArrayList<Book> books = new ArrayList<Book>();
        String sql = "SELECT * FROM books ORDER BY id";
        Connection connection = DatabaseConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
        ResultSet resultSet = statement.executeQuery();

        while (resultSet.next()) {
            books.add(new Book(
                    resultSet.getInt("id"),
                    resultSet.getString("title"),
                    resultSet.getString("author"),
                    resultSet.getString("category"),
                    resultSet.getInt("total_copies"),
                    resultSet.getInt("available_copies")));
        }

        resultSet.close();
        statement.close();
        connection.close();
        return books;
    }
}
