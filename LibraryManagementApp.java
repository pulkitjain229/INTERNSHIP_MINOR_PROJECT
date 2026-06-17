import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.regex.Pattern;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.RowFilter;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

public class LibraryManagementApp extends JFrame {
    private BookDAO bookDAO = new BookDAO();
    private MemberDAO memberDAO = new MemberDAO();
    private TransactionDAO transactionDAO = new TransactionDAO();

    private JTable bookTable;
    private JTable memberTable;
    private JTable transactionTable;
    private DefaultTableModel bookModel;
    private DefaultTableModel memberModel;
    private DefaultTableModel transactionModel;

    private JTextField bookSearchField;
    private JTextField memberSearchField;
    private TableRowSorter<DefaultTableModel> bookSorter;
    private TableRowSorter<DefaultTableModel> memberSorter;

    private JTextField titleField;
    private JTextField authorField;
    private JTextField categoryField;
    private JTextField copiesField;

    private JTextField memberNameField;
    private JTextField phoneField;
    private JTextField emailField;

    private JComboBox<String> issueBookCombo;
    private JComboBox<String> issueMemberCombo;

    public LibraryManagementApp() {
        setTitle("Library Management System");
        setSize(950, 620);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        try {
            DatabaseConnection.setupDatabase();
            createGui();
            loadAllData();
            setVisible(true);
        } catch (SQLException exception) {
            showError("Database connection failed. Check MySQL username/password in DatabaseConnection.java.\n\n"
                    + exception.getMessage());
        }
    }

    private void createGui() {
        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Books", createBooksPanel());
        tabs.addTab("Members", createMembersPanel());
        tabs.addTab("Issue / Return", createIssueReturnPanel());
        add(tabs, BorderLayout.CENTER);
    }

    private JPanel createBooksPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));

        bookModel = new DefaultTableModel(new String[]{"ID", "Title", "Author", "Category", "Total", "Available"}, 0);
        bookTable = new JTable(bookModel);
        bookSorter = new TableRowSorter<DefaultTableModel>(bookModel);
        bookTable.setRowSorter(bookSorter);

        JPanel form = new JPanel(new GridLayout(2, 5, 8, 8));
        titleField = new JTextField();
        authorField = new JTextField();
        categoryField = new JTextField();
        copiesField = new JTextField();

        form.add(new JLabel("Title"));
        form.add(new JLabel("Author"));
        form.add(new JLabel("Category"));
        form.add(new JLabel("Copies"));
        form.add(new JLabel(""));
        form.add(titleField);
        form.add(authorField);
        form.add(categoryField);
        form.add(copiesField);

        JButton addButton = new JButton("Add");
        form.add(addButton);

        JPanel buttons = new JPanel();
        JButton updateButton = new JButton("Update Selected");
        JButton deleteButton = new JButton("Delete Selected");
        JButton clearButton = new JButton("Clear");
        bookSearchField = new JTextField(22);
        JButton searchButton = new JButton("Search");
        JButton showAllButton = new JButton("Show All");

        buttons.add(updateButton);
        buttons.add(deleteButton);
        buttons.add(clearButton);
        buttons.add(new JLabel("Search"));
        buttons.add(bookSearchField);
        buttons.add(searchButton);
        buttons.add(showAllButton);

        panel.add(form, BorderLayout.NORTH);
        panel.add(new JScrollPane(bookTable), BorderLayout.CENTER);
        panel.add(buttons, BorderLayout.SOUTH);

        addButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent event) {
                addBook();
            }
        });

        updateButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent event) {
                updateBook();
            }
        });

        deleteButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent event) {
                deleteBook();
            }
        });

        clearButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent event) {
                clearBookFields();
            }
        });

        searchButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent event) {
                bookSorter.setRowFilter(RowFilter.regexFilter("(?i)" + Pattern.quote(bookSearchField.getText())));
            }
        });

        showAllButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent event) {
                bookSearchField.setText("");
                bookSorter.setRowFilter(null);
            }
        });

        bookTable.getSelectionModel().addListSelectionListener(event -> fillBookFieldsFromTable());
        return panel;
    }

    private JPanel createMembersPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));

        memberModel = new DefaultTableModel(new String[]{"ID", "Name", "Phone", "Email"}, 0);
        memberTable = new JTable(memberModel);
        memberSorter = new TableRowSorter<DefaultTableModel>(memberModel);
        memberTable.setRowSorter(memberSorter);

        JPanel form = new JPanel(new GridLayout(2, 4, 8, 8));
        memberNameField = new JTextField();
        phoneField = new JTextField();
        emailField = new JTextField();

        form.add(new JLabel("Name"));
        form.add(new JLabel("Phone"));
        form.add(new JLabel("Email"));
        form.add(new JLabel(""));
        form.add(memberNameField);
        form.add(phoneField);
        form.add(emailField);

        JButton addButton = new JButton("Add");
        form.add(addButton);

        JPanel buttons = new JPanel();
        JButton updateButton = new JButton("Update Selected");
        JButton deleteButton = new JButton("Delete Selected");
        JButton clearButton = new JButton("Clear");
        memberSearchField = new JTextField(22);
        JButton searchButton = new JButton("Search");
        JButton showAllButton = new JButton("Show All");

        buttons.add(updateButton);
        buttons.add(deleteButton);
        buttons.add(clearButton);
        buttons.add(new JLabel("Search"));
        buttons.add(memberSearchField);
        buttons.add(searchButton);
        buttons.add(showAllButton);

        panel.add(form, BorderLayout.NORTH);
        panel.add(new JScrollPane(memberTable), BorderLayout.CENTER);
        panel.add(buttons, BorderLayout.SOUTH);

        addButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent event) {
                addMember();
            }
        });

        updateButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent event) {
                updateMember();
            }
        });

        deleteButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent event) {
                deleteMember();
            }
        });

        clearButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent event) {
                clearMemberFields();
            }
        });

        searchButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent event) {
                memberSorter.setRowFilter(RowFilter.regexFilter("(?i)" + Pattern.quote(memberSearchField.getText())));
            }
        });

        showAllButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent event) {
                memberSearchField.setText("");
                memberSorter.setRowFilter(null);
            }
        });

        memberTable.getSelectionModel().addListSelectionListener(event -> fillMemberFieldsFromTable());
        return panel;
    }

    private JPanel createIssueReturnPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));

        JPanel issuePanel = new JPanel();
        issueBookCombo = new JComboBox<String>();
        issueMemberCombo = new JComboBox<String>();
        JButton issueButton = new JButton("Issue Book");
        JButton returnButton = new JButton("Return Selected");
        JButton refreshButton = new JButton("Refresh");

        issuePanel.add(new JLabel("Book"));
        issuePanel.add(issueBookCombo);
        issuePanel.add(new JLabel("Member"));
        issuePanel.add(issueMemberCombo);
        issuePanel.add(issueButton);
        issuePanel.add(returnButton);
        issuePanel.add(refreshButton);

        transactionModel = new DefaultTableModel(new String[]{"ID", "Book", "Member", "Issue Date", "Return Date", "Status"}, 0);
        transactionTable = new JTable(transactionModel);
        transactionTable.setAutoCreateRowSorter(true);

        panel.add(issuePanel, BorderLayout.NORTH);
        panel.add(new JScrollPane(transactionTable), BorderLayout.CENTER);

        issueButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent event) {
                issueBook();
            }
        });

        returnButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent event) {
                returnBook();
            }
        });

        refreshButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent event) {
                loadAllData();
            }
        });

        return panel;
    }

    private void addBook() {
        try {
            String title = titleField.getText().trim();
            String author = authorField.getText().trim();
            String category = categoryField.getText().trim();
            int copies = Integer.parseInt(copiesField.getText().trim());

            if (title.isEmpty() || author.isEmpty() || category.isEmpty() || copies <= 0) {
                showError("Please enter valid book details.");
                return;
            }

            bookDAO.addBook(title, author, category, copies);
            clearBookFields();
            loadAllData();
            showMessage("Book added successfully.");
        } catch (NumberFormatException exception) {
            showError("Copies must be a number.");
        } catch (SQLException exception) {
            showError(exception.getMessage());
        }
    }

    private void updateBook() {
        int selectedRow = getSelectedModelRow(bookTable);
        if (selectedRow == -1) {
            showError("Select a book first.");
            return;
        }

        try {
            int id = Integer.parseInt(bookModel.getValueAt(selectedRow, 0).toString());
            int oldTotal = Integer.parseInt(bookModel.getValueAt(selectedRow, 4).toString());
            int oldAvailable = Integer.parseInt(bookModel.getValueAt(selectedRow, 5).toString());
            int copies = Integer.parseInt(copiesField.getText().trim());
            int issuedCopies = oldTotal - oldAvailable;
            int newAvailable = copies - issuedCopies;

            if (titleField.getText().trim().isEmpty() || authorField.getText().trim().isEmpty()
                    || categoryField.getText().trim().isEmpty() || copies <= 0 || newAvailable < 0) {
                showError("Enter valid book details. Total copies cannot be less than issued copies.");
                return;
            }

            bookDAO.updateBook(id, titleField.getText().trim(), authorField.getText().trim(),
                    categoryField.getText().trim(), copies, newAvailable);
            clearBookFields();
            loadAllData();
            showMessage("Book updated successfully.");
        } catch (Exception exception) {
            showError("Enter valid book details before updating.");
        }
    }

    private void deleteBook() {
        int selectedRow = getSelectedModelRow(bookTable);
        if (selectedRow == -1) {
            showError("Select a book first.");
            return;
        }

        try {
            int id = Integer.parseInt(bookModel.getValueAt(selectedRow, 0).toString());
            bookDAO.deleteBook(id);
            clearBookFields();
            loadAllData();
            showMessage("Book deleted successfully.");
        } catch (SQLException exception) {
            showError("This book cannot be deleted if it has transaction records.");
        }
    }

    private void addMember() {
        try {
            String name = memberNameField.getText().trim();
            String phone = phoneField.getText().trim();
            String email = emailField.getText().trim();

            if (name.isEmpty() || phone.isEmpty() || email.isEmpty()) {
                showError("Please enter all member details.");
                return;
            }

            memberDAO.addMember(name, phone, email);
            clearMemberFields();
            loadAllData();
            showMessage("Member added successfully.");
        } catch (SQLException exception) {
            showError(exception.getMessage());
        }
    }

    private void updateMember() {
        int selectedRow = getSelectedModelRow(memberTable);
        if (selectedRow == -1) {
            showError("Select a member first.");
            return;
        }

        try {
            int id = Integer.parseInt(memberModel.getValueAt(selectedRow, 0).toString());
            memberDAO.updateMember(id, memberNameField.getText().trim(), phoneField.getText().trim(), emailField.getText().trim());
            clearMemberFields();
            loadAllData();
            showMessage("Member updated successfully.");
        } catch (SQLException exception) {
            showError(exception.getMessage());
        }
    }

    private void deleteMember() {
        int selectedRow = getSelectedModelRow(memberTable);
        if (selectedRow == -1) {
            showError("Select a member first.");
            return;
        }

        try {
            int id = Integer.parseInt(memberModel.getValueAt(selectedRow, 0).toString());
            memberDAO.deleteMember(id);
            clearMemberFields();
            loadAllData();
            showMessage("Member deleted successfully.");
        } catch (SQLException exception) {
            showError("This member cannot be deleted if they have transaction records.");
        }
    }

    private void issueBook() {
        try {
            if (issueBookCombo.getSelectedItem() == null || issueMemberCombo.getSelectedItem() == null) {
                showError("Add at least one book and one member first.");
                return;
            }

            int bookId = getIdFromCombo(issueBookCombo);
            int memberId = getIdFromCombo(issueMemberCombo);
            transactionDAO.issueBook(bookId, memberId);
            loadAllData();
            showMessage("Book issued successfully.");
        } catch (SQLException exception) {
            showError(exception.getMessage());
        }
    }

    private void returnBook() {
        int selectedRow = getSelectedModelRow(transactionTable);
        if (selectedRow == -1) {
            showError("Select an issued transaction first.");
            return;
        }

        try {
            int id = Integer.parseInt(transactionModel.getValueAt(selectedRow, 0).toString());
            transactionDAO.returnBook(id);
            loadAllData();
            showMessage("Book returned successfully.");
        } catch (SQLException exception) {
            showError(exception.getMessage());
        }
    }

    private void loadAllData() {
        try {
            loadBooks();
            loadMembers();
            loadTransactions();
            loadIssueCombos();
        } catch (SQLException exception) {
            showError(exception.getMessage());
        }
    }

    private void loadBooks() throws SQLException {
        bookModel.setRowCount(0);
        ArrayList<Book> books = bookDAO.getAllBooks();

        for (Book book : books) {
            bookModel.addRow(new Object[]{
                    book.getId(),
                    book.getTitle(),
                    book.getAuthor(),
                    book.getCategory(),
                    book.getTotalCopies(),
                    book.getAvailableCopies()
            });
        }
    }

    private void loadMembers() throws SQLException {
        memberModel.setRowCount(0);
        ArrayList<Member> members = memberDAO.getAllMembers();

        for (Member member : members) {
            memberModel.addRow(new Object[]{
                    member.getId(),
                    member.getName(),
                    member.getPhone(),
                    member.getEmail()
            });
        }
    }

    private void loadTransactions() throws SQLException {
        transactionModel.setRowCount(0);
        ArrayList<LibraryTransaction> transactions = transactionDAO.getAllTransactions();

        for (LibraryTransaction transaction : transactions) {
            transactionModel.addRow(new Object[]{
                    transaction.getId(),
                    transaction.getBookTitle(),
                    transaction.getMemberName(),
                    transaction.getIssueDate(),
                    transaction.getReturnDate(),
                    transaction.getStatus()
            });
        }
    }

    private void loadIssueCombos() throws SQLException {
        issueBookCombo.removeAllItems();
        issueMemberCombo.removeAllItems();

        ArrayList<Book> books = bookDAO.getAllBooks();
        for (Book book : books) {
            if (book.getAvailableCopies() > 0) {
                issueBookCombo.addItem(book.getId() + " - " + book.getTitle());
            }
        }

        ArrayList<Member> members = memberDAO.getAllMembers();
        for (Member member : members) {
            issueMemberCombo.addItem(member.getId() + " - " + member.getName());
        }
    }

    private void fillBookFieldsFromTable() {
        int selectedRow = getSelectedModelRow(bookTable);
        if (selectedRow == -1) {
            return;
        }

        titleField.setText(bookModel.getValueAt(selectedRow, 1).toString());
        authorField.setText(bookModel.getValueAt(selectedRow, 2).toString());
        categoryField.setText(bookModel.getValueAt(selectedRow, 3).toString());
        copiesField.setText(bookModel.getValueAt(selectedRow, 4).toString());
    }

    private void fillMemberFieldsFromTable() {
        int selectedRow = getSelectedModelRow(memberTable);
        if (selectedRow == -1) {
            return;
        }

        memberNameField.setText(memberModel.getValueAt(selectedRow, 1).toString());
        phoneField.setText(memberModel.getValueAt(selectedRow, 2).toString());
        emailField.setText(memberModel.getValueAt(selectedRow, 3).toString());
    }

    private int getSelectedModelRow(JTable table) {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            return -1;
        }
        return table.convertRowIndexToModel(selectedRow);
    }

    private int getIdFromCombo(JComboBox<String> comboBox) {
        String text = comboBox.getSelectedItem().toString();
        return Integer.parseInt(text.substring(0, text.indexOf(" - ")));
    }

    private void clearBookFields() {
        titleField.setText("");
        authorField.setText("");
        categoryField.setText("");
        copiesField.setText("");
        bookTable.clearSelection();
    }

    private void clearMemberFields() {
        memberNameField.setText("");
        phoneField.setText("");
        emailField.setText("");
        memberTable.clearSelection();
    }

    private void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
