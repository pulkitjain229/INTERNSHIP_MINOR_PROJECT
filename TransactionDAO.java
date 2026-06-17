import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class TransactionDAO {
    public void issueBook(int bookId, int memberId) throws SQLException {
        Connection connection = DatabaseConnection.getConnection();
        connection.setAutoCommit(false);

        try {
            PreparedStatement checkStatement = connection.prepareStatement("SELECT available_copies FROM books WHERE id=?");
            checkStatement.setInt(1, bookId);
            ResultSet resultSet = checkStatement.executeQuery();

            if (!resultSet.next() || resultSet.getInt("available_copies") <= 0) {
                throw new SQLException("This book is not available right now.");
            }

            PreparedStatement transactionStatement = connection.prepareStatement(
                    "INSERT INTO transactions (book_id, member_id, issue_date, status) VALUES (?, ?, CURDATE(), 'Issued')");
            transactionStatement.setInt(1, bookId);
            transactionStatement.setInt(2, memberId);
            transactionStatement.executeUpdate();

            PreparedStatement bookStatement = connection.prepareStatement(
                    "UPDATE books SET available_copies = available_copies - 1 WHERE id=?");
            bookStatement.setInt(1, bookId);
            bookStatement.executeUpdate();

            connection.commit();
            resultSet.close();
            checkStatement.close();
            transactionStatement.close();
            bookStatement.close();
        } catch (SQLException exception) {
            connection.rollback();
            throw exception;
        } finally {
            connection.close();
        }
    }

    public void returnBook(int transactionId) throws SQLException {
        Connection connection = DatabaseConnection.getConnection();
        connection.setAutoCommit(false);

        try {
            PreparedStatement findStatement = connection.prepareStatement(
                    "SELECT book_id FROM transactions WHERE id=? AND status='Issued'");
            findStatement.setInt(1, transactionId);
            ResultSet resultSet = findStatement.executeQuery();

            if (!resultSet.next()) {
                throw new SQLException("Select a valid issued transaction.");
            }

            int bookId = resultSet.getInt("book_id");

            PreparedStatement transactionStatement = connection.prepareStatement(
                    "UPDATE transactions SET return_date=CURDATE(), status='Returned' WHERE id=?");
            transactionStatement.setInt(1, transactionId);
            transactionStatement.executeUpdate();

            PreparedStatement bookStatement = connection.prepareStatement(
                    "UPDATE books SET available_copies = available_copies + 1 WHERE id=?");
            bookStatement.setInt(1, bookId);
            bookStatement.executeUpdate();

            connection.commit();
            resultSet.close();
            findStatement.close();
            transactionStatement.close();
            bookStatement.close();
        } catch (SQLException exception) {
            connection.rollback();
            throw exception;
        } finally {
            connection.close();
        }
    }

    public ArrayList<LibraryTransaction> getAllTransactions() throws SQLException {
        ArrayList<LibraryTransaction> transactions = new ArrayList<LibraryTransaction>();
        String sql = "SELECT t.id, b.title, m.name, t.issue_date, t.return_date, t.status "
                + "FROM transactions t "
                + "JOIN books b ON t.book_id = b.id "
                + "JOIN members m ON t.member_id = m.id "
                + "ORDER BY t.id DESC";

        Connection connection = DatabaseConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
        ResultSet resultSet = statement.executeQuery();

        while (resultSet.next()) {
            String returnDate = resultSet.getString("return_date");
            if (returnDate == null) {
                returnDate = "";
            }

            transactions.add(new LibraryTransaction(
                    resultSet.getInt("id"),
                    resultSet.getString("title"),
                    resultSet.getString("name"),
                    resultSet.getString("issue_date"),
                    returnDate,
                    resultSet.getString("status")));
        }

        resultSet.close();
        statement.close();
        connection.close();
        return transactions;
    }
}
