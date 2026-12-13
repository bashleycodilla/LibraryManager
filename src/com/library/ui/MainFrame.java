package com.library.ui;

import com.library.model.Book;
import com.library.model.LibraryItem;
import com.library.service.Library;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.List;
import java.util.UUID;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class MainFrame extends JFrame{
    private static final String[] GENRES = {
            "Fiction", "Non-Fiction", "Romance", "Adventure", "Fantasy",
            "Science Fiction", "Mystery", "Horror", "Biography", "History"
    };

    private Library library;
    private JTextField titleField;
    private JTextField authorField;
    private JTextField yearField;
    private JComboBox<String> genreCombo;
    private JTextField searchField;
    private JTable table;
    private DefaultTableModel tableModel;

    public MainFrame(){
        this.library = new Library();
        setTitle("Personal Library Manager");
        setSize(820, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        initUI();
        refreshTable(library.getAllItems());
    }

    private void initUI(){
        setLayout(new BorderLayout(8, 8));

        JPanel topPanel = new JPanel(new GridLayout(2, 1, 4, 4));
        JPanel formPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        titleField = new JTextField(14);
        authorField = new JTextField(14);
        yearField = new JTextField(6);
        genreCombo = new JComboBox<>(GENRES);

        formPanel.add(new JLabel("Title:"));
        formPanel.add(titleField);
        formPanel.add(new JLabel("Author:"));
        formPanel.add(authorField);
        formPanel.add(new JLabel("Year:"));
        formPanel.add(yearField);
        formPanel.add(new JLabel("Genre:"));
        formPanel.add(genreCombo);

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchField = new JTextField(20);
        JButton searchBtn = new JButton("Search");
        JButton clearBtn = new JButton("Clear");
        searchBtn.addActionListener(e -> refreshTable(library.search(searchField.getText())));
        searchField.addActionListener(e -> refreshTable(library.search(searchField.getText())));
        clearBtn.addActionListener(e -> {
            searchField.setText("");
            refreshTable(library.getAllItems());
        });

        searchPanel.add(new JLabel("Search (Title/Author):"));
        searchPanel.add(searchField);
        searchPanel.add(searchBtn);
        searchPanel.add(clearBtn);

        topPanel.add(formPanel);
        topPanel.add(searchPanel);
        add(topPanel, BorderLayout.NORTH);

        String[] columns = {"ID", "Title", "Author", "Year", "Genre", "Status"};
        tableModel = new DefaultTableModel(columns, 0){
            @Override
            public boolean isCellEditable(int row, int column){
                return false;
            }
        };
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton addBtn = new JButton("Add");
        JButton editBtn = new JButton("Edit");
        JButton deleteBtn = new JButton("Delete");
        JButton borrowBtn = new JButton("Borrow / Return");

        addBtn.addActionListener(e -> handleAdd());
        editBtn.addActionListener(e -> handleEdit());
        deleteBtn.addActionListener(e -> handleDelete());
        borrowBtn.addActionListener(e -> handleBorrowOrReturn());

        bottomPanel.add(addBtn);
        bottomPanel.add(editBtn);
        bottomPanel.add(deleteBtn);
        bottomPanel.add(borrowBtn);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void handleAdd(){
        String title = titleField.getText().trim();
        String author = authorField.getText().trim();
        if(title.isEmpty() || author.isEmpty()){
            JOptionPane.showMessageDialog(this, "Title and author cannot be empty.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        int year;
        try{
            year = parseAndValidateYear(yearField.getText());
        } catch(IllegalArgumentException ex){
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        String genre = (String) genreCombo.getSelectedItem();
        String id = "B-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
        library.addItem(new Book(id, title, year, author, genre));
        refreshTable(library.getAllItems());
        clearForm();
    }

    private void handleEdit(){
        int row = table.getSelectedRow();
        if(row == -1){
            JOptionPane.showMessageDialog(this, "Select a row to edit.", "Selection Required", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String title = titleField.getText().trim();
        String author = authorField.getText().trim();
        if(title.isEmpty() || author.isEmpty()){
            JOptionPane.showMessageDialog(this, "Title and author cannot be empty.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        int year;
        try{
            year = parseAndValidateYear(yearField.getText());
        } catch(IllegalArgumentException ex){
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        String id = (String) tableModel.getValueAt(row, 0);
        LibraryItem item = library.findById(id);
        if(item != null){
            item.setTitle(title);
            item.setYear(year);
            if(item instanceof Book){
                Book book = (Book) item;
                book.setAuthor(author);
                book.setGenre((String) genreCombo.getSelectedItem());
            }
        }
        refreshTable(library.getAllItems());
        clearForm();
    }

    private void handleDelete(){
        int row = table.getSelectedRow();
        if(row == -1){
            JOptionPane.showMessageDialog(this, "Select a row to delete.", "Selection Required", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(
                this, "Delete this book?", "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if(confirm == JOptionPane.YES_OPTION){
            String id = (String) tableModel.getValueAt(row, 0);
            library.removeItemById(id);
        }
        refreshTable(library.getAllItems());
    }

    private void handleBorrowOrReturn(){
        int row = table.getSelectedRow();
        if(row == -1){
            JOptionPane.showMessageDialog(this, "Select a book first.", "Selection Required", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String id = (String) tableModel.getValueAt(row, 0);
        LibraryItem item = library.findById(id);
        if(!(item instanceof Book)){
            JOptionPane.showMessageDialog(this, "Only books can be borrowed or returned.", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        Book book = (Book) item;
        if(book.isBorrowed()){
            book.returnItem();
        } else{
            String borrower = JOptionPane.showInputDialog(this, "Enter borrower name:");
            if(borrower != null && !borrower.trim().isEmpty()){
                book.borrow(borrower.trim());
            }
        }
        refreshTable(library.getAllItems());
    }

    private int parseAndValidateYear(String raw){
        int year;
        try{
            year = Integer.parseInt(raw.trim());
        } catch(NumberFormatException ex){
            throw new IllegalArgumentException("Year must be a valid number.");
        }
        int maxYear = LibraryItem.getCurrentYear();
        if(year < LibraryItem.MIN_YEAR || year > maxYear){
            throw new IllegalArgumentException("Year must be between " + LibraryItem.MIN_YEAR + " and " + maxYear + ".");
        }
        return year;
    }

    private void refreshTable(List<LibraryItem> items){
        tableModel.setRowCount(0);
        for(LibraryItem item : items){
            tableModel.addRow(new Object[]{
                    item.getId(),
                    item.getTitle(),
                    item.getDisplayCreator(),
                    item.getYear(),
                    item.getDisplayGenre(),
                    item.getDisplayStatus()
            });
        }
    }

    private void clearForm(){
        titleField.setText("");
        authorField.setText("");
        yearField.setText("");
        genreCombo.setSelectedIndex(0);
    }
}