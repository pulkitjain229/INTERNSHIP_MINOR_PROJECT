import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseConnection {
        private static final String DRIVER_CLASS = "com.mysql.cj.jdbc.Driver";
        private static final String SERVER_URL = "jdbc:mysql://localhost:3306/?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
        private static final String DATABASE_URL = "jdbc:mysql://localhost:3306/library_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
        private static final String USERNAME = "root";
        private static final String PASSWORD = "";

        public static Connection getConnection() throws SQLException {
                try {
                        Class.forName(DRIVER_CLASS);
                } catch (ClassNotFoundException e) {
                        throw new SQLException("MySQL driver not found", e);
                }
                return DriverManager.getConnection(DATABASE_URL, USERNAME, PASSWORD);
        }

        public static void setupDatabase() throws SQLException {
                try (Connection serverConnection = DriverManager.getConnection(SERVER_URL, USERNAME, PASSWORD);
                                Statement serverStatement = serverConnection.createStatement()) {
                        serverStatement.executeUpdate("CREATE DATABASE IF NOT EXISTS library_db");
                }

                try (Connection connection = getConnection();
                                Statement statement = connection.createStatement()) {
                        statement.executeUpdate("CREATE TABLE IF NOT EXISTS books ("
                                        + "id INT PRIMARY KEY AUTO_INCREMENT,"
                                        + "title VARCHAR(150) NOT NULL,"
                                        + "author VARCHAR(100) NOT NULL,"
                                        + "category VARCHAR(80) NOT NULL,"
                                        + "total_copies INT NOT NULL,"
                                        + "available_copies INT NOT NULL)");

                        statement.executeUpdate("CREATE TABLE IF NOT EXISTS members ("
                                        + "id INT PRIMARY KEY AUTO_INCREMENT,"
                                        + "name VARCHAR(100) NOT NULL,"
                                        + "phone VARCHAR(20) NOT NULL,"
                                        + "email VARCHAR(100) NOT NULL)");

                        statement.executeUpdate("CREATE TABLE IF NOT EXISTS transactions ("
                                        + "id INT PRIMARY KEY AUTO_INCREMENT,"
                                        + "book_id INT NOT NULL,"
                                        + "member_id INT NOT NULL,"
                                        + "issue_date DATE NOT NULL,"
                                        + "return_date DATE,"
                                        + "status VARCHAR(20) NOT NULL,"
                                        + "FOREIGN KEY (book_id) REFERENCES books(id),"
                                        + "FOREIGN KEY (member_id) REFERENCES members(id))");

                        addSampleData(statement);
                }
        }

        private static void addSampleData(Statement statement) throws SQLException {
                statement.executeUpdate("INSERT INTO books (title, author, category, total_copies, available_copies) "
                                + "SELECT 'Clean Code', 'Robert C. Martin', 'Programming', 5, 5 "
                                + "WHERE NOT EXISTS (SELECT 1 FROM books WHERE title='Clean Code')");

                statement.executeUpdate("INSERT INTO books (title, author, category, total_copies, available_copies) "
                                + "SELECT 'Introduction to Algorithms', 'Cormen', 'Computer Science', 3, 3 "
                                + "WHERE NOT EXISTS (SELECT 1 FROM books WHERE title='Introduction to Algorithms')");

                statement.executeUpdate("INSERT INTO books (title, author, category, total_copies, available_copies) "
                                + "SELECT 'The Alchemist', 'Paulo Coelho', 'Fiction', 4, 4 "
                                + "WHERE NOT EXISTS (SELECT 1 FROM books WHERE title='The Alchemist')");

                statement.executeUpdate("INSERT INTO members (name, phone, email) "
                                + "SELECT 'Amit Kumar', '9876543210', 'amit@example.com' "
                                + "WHERE NOT EXISTS (SELECT 1 FROM members WHERE email='amit@example.com')");

                statement.executeUpdate("INSERT INTO members (name, phone, email) "
                                + "SELECT 'Priya Sharma', '9123456780', 'priya@example.com' "
                                + "WHERE NOT EXISTS (SELECT 1 FROM members WHERE email='priya@example.com')");
        }
}
