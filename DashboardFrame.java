package views;

import database.DataStore;
import models.Models.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.UUID;

public class DashboardFrame extends JFrame {

    private final Color NAVY = new Color(25, 47, 82);
    private final Color ORANGE = new Color(235, 119, 43);
    private final Color BACKGROUND = new Color(244, 246, 249);
    private final Color WHITE = Color.WHITE;

    private DataStore data;

    private JPanel content;
    private CardLayout cardLayout;

    private JLabel totalLabel;
    private JLabel availableLabel;
    private JLabel borrowedLabel;
    private JLabel pendingLabel;

    private String currentPage = "Dashboard";

    public DashboardFrame() {

        data = DataStore.load();

        setTitle("LSPU EquipTrack - Dashboard");
        setSize(1150, 700);
        setMinimumSize(new Dimension(950, 600));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        createSidebar();

        cardLayout = new CardLayout();
        content = new JPanel(cardLayout);
        content.setBackground(BACKGROUND);

        add(content, BorderLayout.CENTER);

        showPage("Dashboard");
    }

    // SIDEBAR

    private void createSidebar() {

        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(230, 0));
        sidebar.setBackground(NAVY);
        sidebar.setLayout(new BorderLayout());

        JLabel logo = new JLabel("EQUIPTRACK");
        logo.setForeground(WHITE);
        logo.setFont(new Font("Arial", Font.BOLD, 23));
        logo.setBorder(
            BorderFactory.createEmptyBorder(25, 25, 35, 10)
        );

        sidebar.add(logo, BorderLayout.NORTH);

        JPanel menu = new JPanel();
        menu.setLayout(new GridLayout(0, 1));
        menu.setBackground(NAVY);

        String[] buttons = {
            "Dashboard",
            "Equipment",
            "Borrowers",
            "Borrowing Transactions",
            "Returns",
            "Transaction History"
        };

        for (String name : buttons) {

            JButton button = new JButton(name);

            button.setFont(new Font("Arial", Font.PLAIN, 14));
            button.setForeground(WHITE);
            button.setBackground(NAVY);
            button.setFocusPainted(false);
            button.setBorderPainted(false);
            button.setHorizontalAlignment(SwingConstants.LEFT);
            button.setBorder(
                BorderFactory.createEmptyBorder(15, 25, 15, 10)
            );
            button.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
            );

            button.addActionListener(e -> showPage(name));

            menu.add(button);
        }

        sidebar.add(menu, BorderLayout.CENTER);

        JButton logout = new JButton("Logout");

        logout.setForeground(WHITE);
        logout.setBackground(NAVY);
        logout.setFont(new Font("Arial", Font.BOLD, 14));
        logout.setFocusPainted(false);
        logout.setBorderPainted(false);
        logout.setCursor(
            Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );

        logout.addActionListener(e -> {

            int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to logout?",
                "Logout",
                JOptionPane.YES_NO_OPTION
            );

            if (choice == JOptionPane.YES_OPTION) {

                data.save();
                dispose();
                new LoginFrame().setVisible(true);
            }
        });

        JPanel logoutPanel = new JPanel(new BorderLayout());
        logoutPanel.setBackground(NAVY);
        logoutPanel.setBorder(
            BorderFactory.createEmptyBorder(15, 10, 20, 10)
        );

        logoutPanel.add(logout, BorderLayout.CENTER);

        sidebar.add(logoutPanel, BorderLayout.SOUTH);

        add(sidebar, BorderLayout.WEST);
    }

    // PAGE NAVIGATION

    private void showPage(String page) {

        currentPage = page;

        content.removeAll();

        switch (page) {

            case "Dashboard":
                content.add(createDashboard());
                break;

            case "Equipment":
                content.add(createEquipmentPage());
                break;

            case "Borrowers":
                content.add(createBorrowersPage());
                break;

            case "Borrowing Transactions":
                content.add(createBorrowPage());
                break;

            case "Returns":
                content.add(createReturnsPage());
                break;

            case "Transaction History":
                content.add(createHistoryPage());
                break;
        }

        content.revalidate();
        content.repaint();
    }

    // GENERAL PAGE DESIGN

    private JPanel createPage(String title, String subtitle) {

        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBackground(BACKGROUND);
        panel.setBorder(
            BorderFactory.createEmptyBorder(25, 30, 25, 30)
        );

        JPanel heading = new JPanel();
        heading.setLayout(new BoxLayout(heading, BoxLayout.Y_AXIS));
        heading.setBackground(BACKGROUND);

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 30));
        titleLabel.setForeground(NAVY);

        JLabel subtitleLabel = new JLabel(subtitle);
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitleLabel.setForeground(Color.GRAY);

        heading.add(titleLabel);
        heading.add(Box.createVerticalStrut(8));
        heading.add(subtitleLabel);

        panel.add(heading, BorderLayout.NORTH);

        return panel;
    }

    private JPanel createTablePanel(JTable table) {

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(WHITE);
        panel.setBorder(
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );

        table.setRowHeight(30);
        table.setFont(new Font("Arial", Font.PLAIN, 13));

        table.getTableHeader().setFont(
            new Font("Arial", Font.BOLD, 13)
        );

        table.getTableHeader().setBackground(NAVY);
        table.getTableHeader().setForeground(WHITE);

        JScrollPane scroll = new JScrollPane(table);

        panel.add(scroll, BorderLayout.CENTER);

        return panel;
    }

    private DefaultTableModel createModel(String... columns) {

        return new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }

    private JButton createButton(String text) {

        JButton button = new JButton(text);

        button.setBackground(ORANGE);
        button.setForeground(WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(
            Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );
        button.setMargin(new Insets(10, 18, 10, 18));

        return button;
    }

    private void refresh() {

        data.save();
        showPage(currentPage);
    }

    // DASHBOARD

    private JPanel createDashboard() {

        JPanel panel = createPage(
            "Dashboard",
            "Welcome, Administrator!"
        );

        JPanel center = new JPanel();
        center.setBackground(BACKGROUND);
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));

        JPanel cards = new JPanel(new GridLayout(1, 4, 15, 0));
        cards.setBackground(BACKGROUND);

        int total = 0;
        int available = 0;
        int borrowed = 0;
        int pending = 0;

        for (Equipment equipment : data.equipment) {

            total += equipment.getQuantity();
            available += equipment.getAvailable();
        }

        for (BorrowTransaction transaction : data.transactions) {

            if (!transaction.isReturned()) {

                borrowed += transaction.getQuantity();
                pending++;
            }
        }

        cards.add(createStatCard("Total Equipment", total));
        cards.add(createStatCard("Available", available));
        cards.add(createStatCard("Borrowed", borrowed));
        cards.add(createStatCard("Pending Returns", pending));

        JPanel recentPanel = new JPanel(new BorderLayout(10, 10));
        recentPanel.setBackground(WHITE);
        recentPanel.setBorder(
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        JLabel recentTitle =
            new JLabel("Recent Borrowing Transactions");

        recentTitle.setFont(
            new Font("Arial", Font.BOLD, 18)
        );

        DefaultTableModel model = createModel(
            "Transaction ID",
            "Borrower",
            "Equipment",
            "Borrow Date",
            "Return Date",
            "Status"
        );

        for (int i = data.transactions.size() - 1; i >= 0; i--) {

            BorrowTransaction t = data.transactions.get(i);

            model.addRow(new Object[] {
                t.getId(),
                t.getBorrowerName(),
                t.getEquipmentName(),
                t.getBorrowDate(),
                t.getDueDate(),
                t.getStatus()
            });
        }

        JTable table = new JTable(model);

        recentPanel.add(recentTitle, BorderLayout.NORTH);
        recentPanel.add(new JScrollPane(table), BorderLayout.CENTER);

        center.add(cards);
        center.add(Box.createVerticalStrut(20));
        center.add(recentPanel);

        panel.add(center, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createStatCard(String title, int value) {

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(WHITE);
        card.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(220, 225, 232)
                ),
                BorderFactory.createEmptyBorder(20, 15, 20, 15)
            )
        );

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        titleLabel.setForeground(Color.GRAY);

        JLabel valueLabel = new JLabel(String.valueOf(value));
        valueLabel.setFont(new Font("Arial", Font.BOLD, 30));
        valueLabel.setForeground(ORANGE);

        card.add(titleLabel);
        card.add(Box.createVerticalStrut(12));
        card.add(valueLabel);

        return card;
    }

    // EQUIPMENT MANAGEMENT

    private JPanel createEquipmentPage() {

        JPanel panel = createPage(
            "Equipment Management",
            "Manage university equipment and availability."
        );

        DefaultTableModel model = createModel(
            "Equipment ID",
            "Name",
            "Category",
            "Quantity",
            "Available",
            "Condition"
        );

        for (Equipment e : data.equipment) {

            model.addRow(new Object[] {
                e.getId(),
                e.getName(),
                e.getCategory(),
                e.getQuantity(),
                e.getAvailable(),
                e.getCondition()
            });
        }

        JTable table = new JTable(model);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT));
        actions.setBackground(BACKGROUND);

        JButton add = createButton("Add Equipment");
        JButton edit = createButton("Edit Equipment");
        JButton delete = createButton("Delete Equipment");

        add.addActionListener(e -> addEquipment());
        edit.addActionListener(e -> editEquipment(table));
        delete.addActionListener(e -> deleteEquipment(table));

        actions.add(add);
        actions.add(edit);
        actions.add(delete);

        panel.add(actions, BorderLayout.NORTH);
        panel.add(createTablePanel(table), BorderLayout.CENTER);

        return panel;
    }

    private void addEquipment() {

        JTextField id = new JTextField();
        JTextField name = new JTextField();
        JTextField category = new JTextField();
        JTextField quantity = new JTextField();

        String[] conditions = {
            "Good", "Fair", "For Repair", "Damaged"
        };

        JComboBox<String> condition =
            new JComboBox<>(conditions);

        Object[] fields = {
            "Equipment ID:", id,
            "Equipment Name:", name,
            "Category:", category,
            "Quantity:", quantity,
            "Condition:", condition
        };

        int result = JOptionPane.showConfirmDialog(
            this,
            fields,
            "Add Equipment",
            JOptionPane.OK_CANCEL_OPTION
        );

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        try {

            String equipmentId = id.getText().trim();

            if (equipmentId.isEmpty()
                || name.getText().trim().isEmpty()
                || category.getText().trim().isEmpty()) {

                throw new IllegalArgumentException(
                    "Please complete all fields."
                );
            }

            for (Equipment e : data.equipment) {

                if (e.getId().equalsIgnoreCase(equipmentId)) {

                    throw new IllegalArgumentException(
                        "Equipment ID already exists."
                    );
                }
            }

            int qty = Integer.parseInt(quantity.getText());

            if (qty < 1) {

                throw new IllegalArgumentException(
                    "Quantity must be at least 1."
                );
            }

            Equipment equipment = new Equipment(
                equipmentId,
                name.getText().trim(),
                category.getText().trim(),
                qty,
                (String) condition.getSelectedItem()
            );

            data.equipment.add(equipment);

            refresh();

            JOptionPane.showMessageDialog(
                this,
                "Equipment successfully added!"
            );

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                this,
                ex.getMessage(),
                "Invalid Input",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void editEquipment(JTable table) {

        int row = table.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(
                this,
                "Please select equipment first."
            );

            return;
        }

        Equipment equipment = data.equipment.get(
            table.convertRowIndexToModel(row)
        );

        JTextField name = new JTextField(equipment.getName());
        JTextField category =
            new JTextField(equipment.getCategory());

        JTextField quantity =
            new JTextField(String.valueOf(equipment.getQuantity()));

        String[] conditions = {
            "Good", "Fair", "For Repair", "Damaged"
        };

        JComboBox<String> condition =
            new JComboBox<>(conditions);

        condition.setSelectedItem(equipment.getCondition());

        Object[] fields = {
            "Equipment Name:", name,
            "Category:", category,
            "Quantity:", quantity,
            "Condition:", condition
        };

        int result = JOptionPane.showConfirmDialog(
            this,
            fields,
            "Edit Equipment",
            JOptionPane.OK_CANCEL_OPTION
        );

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        try {

            int qty = Integer.parseInt(quantity.getText());

            if (qty < 1) {
                throw new IllegalArgumentException(
                    "Quantity must be at least 1."
                );
            }

            if (qty < equipment.getQuantity()
                - equipment.getAvailable()) {

                throw new IllegalArgumentException(
                    "Quantity cannot be lower than borrowed units."
                );
            }

            equipment.setName(name.getText().trim());
            equipment.setCategory(category.getText().trim());
            equipment.setQuantity(qty);
            equipment.setCondition(
                (String) condition.getSelectedItem()
            );

            refresh();

            JOptionPane.showMessageDialog(
                this,
                "Equipment successfully updated!"
            );

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                this,
                ex.getMessage(),
                "Invalid Input",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void deleteEquipment(JTable table) {

        int row = table.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(
                this,
                "Please select equipment first."
            );

            return;
        }

        Equipment equipment = data.equipment.get(
            table.convertRowIndexToModel(row)
        );

        if (equipment.getAvailable() < equipment.getQuantity()) {

            JOptionPane.showMessageDialog(
                this,
                "Cannot delete equipment with active borrowing."
            );

            return;
        }

        int choice = JOptionPane.showConfirmDialog(
            this,
            "Delete " + equipment.getName() + "?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {

            data.equipment.remove(equipment);

            refresh();
        }
    }

    // BORROWER MANAGEMENT

    private JPanel createBorrowersPage() {

        JPanel panel = createPage(
            "Borrower Management",
            "Register and manage students and faculty members."
        );

        DefaultTableModel model = createModel(
            "Borrower ID",
            "Name",
            "Department",
            "Borrower Type",
            "Borrowing Limit"
        );

        for (Person p : data.borrowers) {

            model.addRow(new Object[] {
                p.getId(),
                p.getName(),
                p.getDepartment(),
                p.getPersonType(),
                p.getBorrowingLimit()
            });
        }

        JTable table = new JTable(model);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT));
        actions.setBackground(BACKGROUND);

        JButton register = createButton("Register Borrower");
        JButton delete = createButton("Delete Borrower");

        register.addActionListener(e -> registerBorrower());
        delete.addActionListener(e -> deleteBorrower(table));

        actions.add(register);
        actions.add(delete);

        panel.add(actions, BorderLayout.NORTH);
        panel.add(createTablePanel(table), BorderLayout.CENTER);

        return panel;
    }

    private void registerBorrower() {

        JTextField id = new JTextField();
        JTextField name = new JTextField();
        JTextField department = new JTextField();

        String[] types = {"Student", "Faculty"};

        JComboBox<String> type = new JComboBox<>(types);

        Object[] fields = {
            "Borrower ID:", id,
            "Full Name:", name,
            "Department:", department,
            "Borrower Type:", type
        };

        int result = JOptionPane.showConfirmDialog(
            this,
            fields,
            "Register Borrower",
            JOptionPane.OK_CANCEL_OPTION
        );

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        try {

            String borrowerId = id.getText().trim();
            String borrowerName = name.getText().trim();
            String borrowerDepartment = department.getText().trim();

            if (borrowerId.isEmpty()
                || borrowerName.isEmpty()
                || borrowerDepartment.isEmpty()) {

                throw new IllegalArgumentException(
                    "Please complete all fields."
                );
            }

            for (Person p : data.borrowers) {

                if (p.getId().equalsIgnoreCase(borrowerId)) {

                    throw new IllegalArgumentException(
                        "Borrower ID already exists."
                    );
                }
            }

            Person person;

            if ("Student".equals(type.getSelectedItem())) {

                person = new Student(
                    borrowerId,
                    borrowerName,
                    borrowerDepartment
                );

            } else {

                person = new Faculty(
                    borrowerId,
                    borrowerName,
                    borrowerDepartment
                );
            }

            data.borrowers.add(person);

            refresh();

            JOptionPane.showMessageDialog(
                this,
                "Borrower successfully registered!"
            );

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                this,
                ex.getMessage(),
                "Invalid Input",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void deleteBorrower(JTable table) {

        int row = table.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(
                this,
                "Please select a borrower first."
            );

            return;
        }

        Person person = data.borrowers.get(
            table.convertRowIndexToModel(row)
        );

        for (BorrowTransaction t : data.transactions) {

            if (t.getBorrowerId().equals(person.getId())
                && !t.isReturned()) {

                JOptionPane.showMessageDialog(
                    this,
                    "Cannot delete borrower with active transactions."
                );

                return;
            }
        }

        int choice = JOptionPane.showConfirmDialog(
            this,
            "Delete borrower " + person.getName() + "?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {

            data.borrowers.remove(person);

            refresh();
        }
    }

    // BORROW EQUIPMENT

    private JPanel createBorrowPage() {

        JPanel panel = createPage(
            "Borrowing Transactions",
            "Create a new equipment borrowing transaction."
        );

        JPanel form = new JPanel();
        form.setBackground(WHITE);
        form.setLayout(new GridLayout(0, 2, 15, 15));

        form.setBorder(
            BorderFactory.createEmptyBorder(25, 25, 25, 25)
        );

        JComboBox<Person> borrower =
            new JComboBox<>(data.borrowers.toArray(new Person[0]));

        JComboBox<Equipment> equipment =
            new JComboBox<>(
                data.equipment.stream()
                    .filter(e -> e.getAvailable() > 0
                        && !e.getCondition().equalsIgnoreCase("Damaged")
                        && !e.getCondition().equalsIgnoreCase("For Repair"))
                    .toArray(Equipment[]::new)
            );

        JTextField quantity = new JTextField("1");

        JTextField dueDate = new JTextField(
            LocalDate.now().plusDays(7).toString()
        );

        form.add(new JLabel("Select Borrower:"));
        form.add(borrower);

        form.add(new JLabel("Select Equipment:"));
        form.add(equipment);

        form.add(new JLabel("Quantity:"));
        form.add(quantity);

        form.add(new JLabel("Due Date (YYYY-MM-DD):"));
        form.add(dueDate);

        JButton borrowButton = createButton("Confirm Borrowing");

        borrowButton.addActionListener(e -> {

            try {

                Person selectedBorrower =
                    (Person) borrower.getSelectedItem();

                Equipment selectedEquipment =
                    (Equipment) equipment.getSelectedItem();

                if (selectedBorrower == null) {
                    throw new IllegalArgumentException(
                        "Please register a borrower first."
                    );
                }

                if (selectedEquipment == null) {
                    throw new IllegalArgumentException(
                        "No available equipment to borrow."
                    );
                }

                int qty = Integer.parseInt(quantity.getText());

                LocalDate due = LocalDate.parse(
                    dueDate.getText().trim()
                );

                if (qty < 1) {

                    throw new IllegalArgumentException(
                        "Quantity must be at least 1."
                    );
                }

                if (due.isBefore(LocalDate.now())) {

                    throw new IllegalArgumentException(
                        "Due date cannot be in the past."
                    );
                }

                int currentlyBorrowed = 0;

                for (BorrowTransaction t : data.transactions) {

                    if (t.getBorrowerId().equals(
                            selectedBorrower.getId())
                        && !t.isReturned()) {

                        currentlyBorrowed += t.getQuantity();
                    }
                }

                if (currentlyBorrowed + qty >
                    selectedBorrower.getBorrowingLimit()) {

                    throw new IllegalArgumentException(
                        "Borrowing limit exceeded. Limit: "
                        + selectedBorrower.getBorrowingLimit()
                    );
                }

                selectedEquipment.borrow(qty);

                BorrowTransaction transaction =
                    new BorrowTransaction(
                        "TR-" + UUID.randomUUID()
                            .toString().substring(0, 8).toUpperCase(),
                        selectedBorrower,
                        selectedEquipment,
                        qty,
                        due
                    );

                data.transactions.add(transaction);

                refresh();

                JOptionPane.showMessageDialog(
                    this,
                    "Equipment successfully borrowed!\n"
                    + "Transaction ID: " + transaction.getId()
                );

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Borrowing Error",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        });

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(BACKGROUND);
        wrapper.setBorder(
            BorderFactory.createEmptyBorder(30, 40, 30, 40)
        );

        wrapper.add(form, BorderLayout.CENTER);
        wrapper.add(borrowButton, BorderLayout.SOUTH);

        panel.add(wrapper, BorderLayout.CENTER);

        return panel;
    }

    // RETURNS

    private JPanel createReturnsPage() {

        JPanel panel = createPage(
            "Equipment Returns",
            "Process borrowed equipment returns."
        );

        DefaultTableModel model = createModel(
            "Transaction ID",
            "Borrower",
            "Equipment",
            "Quantity",
            "Borrow Date",
            "Due Date",
            "Status"
        );

        for (BorrowTransaction t : data.transactions) {

            if (!t.isReturned()) {

                model.addRow(new Object[] {
                    t.getId(),
                    t.getBorrowerName(),
                    t.getEquipmentName(),
                    t.getQuantity(),
                    t.getBorrowDate(),
                    t.getDueDate(),
                    t.getStatus()
                });
            }
        }

        JTable table = new JTable(model);

        JButton returnButton = createButton("Process Return");

        returnButton.addActionListener(e -> {

            int row = table.getSelectedRow();

            if (row == -1) {

                JOptionPane.showMessageDialog(
                    this,
                    "Please select a transaction first."
                );

                return;
            }

            String transactionId =
                table.getValueAt(row, 0).toString();

            for (BorrowTransaction t : data.transactions) {

                if (t.getId().equals(transactionId)
                    && !t.isReturned()) {

                    int choice = JOptionPane.showConfirmDialog(
                        this,
                        "Confirm return of "
                        + t.getEquipmentName() + "?",
                        "Process Return",
                        JOptionPane.YES_NO_OPTION
                    );

                    if (choice == JOptionPane.YES_OPTION) {

                        for (Equipment equipment : data.equipment) {

                            if (equipment.getId().equals(
                                t.getEquipmentId())) {

                                equipment.giveBack(t.getQuantity());
                                break;
                            }
                        }

                        t.markReturned();

                        refresh();

                        JOptionPane.showMessageDialog(
                            this,
                            "Equipment successfully returned!"
                        );
                    }

                    return;
                }
            }
        });

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT));
        actions.setBackground(BACKGROUND);
        actions.add(returnButton);

        panel.add(actions, BorderLayout.NORTH);
        panel.add(createTablePanel(table), BorderLayout.CENTER);

        return panel;
    }

    // TRANSACTION HISTORY

    private JPanel createHistoryPage() {

        JPanel panel = createPage(
            "Transaction History",
            "View all borrowing and returning records."
        );

        DefaultTableModel model = createModel(
            "Transaction ID",
            "Borrower ID",
            "Borrower Name",
            "Equipment ID",
            "Equipment Name",
            "Quantity",
            "Borrow Date",
            "Due Date",
            "Returned Date",
            "Status"
        );

        for (BorrowTransaction t : data.transactions) {

            model.addRow(new Object[] {
                t.getId(),
                t.getBorrowerId(),
                t.getBorrowerName(),
                t.getEquipmentId(),
                t.getEquipmentName(),
                t.getQuantity(),
                t.getBorrowDate(),
                t.getDueDate(),
                t.getReturnedDate() == null
                    ? "Not yet returned"
                    : t.getReturnedDate(),
                t.getStatus()
            });
        }

        JTable table = new JTable(model);

        panel.add(createTablePanel(table), BorderLayout.CENTER);

        return panel;
    }
}