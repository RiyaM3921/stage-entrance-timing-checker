
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalTime;
import java.time.Duration;
import java.time.format.DateTimeFormatter;

public class Main extends JFrame {

    private JTextField performerField;
    private JTextField scheduledField;
    private JTextField actualField;

    private JTable table;
    private DefaultTableModel model;

    private JLabel totalLabel;
    private JLabel onTimeLabel;
    private JLabel earlyLabel;
    private JLabel lateLabel;
    private JLabel statusLabel;

    private final DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("HH:mm");

    public Main() {
        setTitle("Stage Entrance Timing Checker");
        setSize(1100, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(true);

        JPanel mainPanel = new JPanel(new BorderLayout(12, 12));
        mainPanel.setBackground(new Color(12, 22, 48));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel heading = new JLabel("STAGE ENTRANCE TIMING CHECKER");
        heading.setFont(new Font("Arial", Font.BOLD, 27));
        heading.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel(
                "Monitor performer entrances and track stage timing"
        );
        subtitle.setForeground(new Color(100, 190, 255));
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));

        JPanel header = new JPanel(new GridLayout(2, 1, 2, 2));
        header.setOpaque(false);
        header.add(heading);
        header.add(subtitle);

        mainPanel.add(header, BorderLayout.NORTH);

        JPanel content = new JPanel(new BorderLayout(12, 12));
        content.setOpaque(false);

        JPanel dashboard = new JPanel(new GridLayout(1, 4, 10, 10));
        dashboard.setOpaque(false);

        totalLabel = createDashboardLabel("TOTAL ENTRANCES", "0");
        onTimeLabel = createDashboardLabel("ON TIME", "0");
        earlyLabel = createDashboardLabel("EARLY", "0");
        lateLabel = createDashboardLabel("LATE", "0");

        dashboard.add(totalLabel);
        dashboard.add(onTimeLabel);
        dashboard.add(earlyLabel);
        dashboard.add(lateLabel);

        JPanel leftPanel = new JPanel();
        leftPanel.setPreferredSize(new Dimension(320, 0));
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBackground(new Color(24, 48, 91));
        leftPanel.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        JLabel formTitle = new JLabel("ENTRANCE CONTROLS");
        formTitle.setForeground(Color.WHITE);
        formTitle.setFont(new Font("Arial", Font.BOLD, 19));

        performerField = createTextField();
        scheduledField = createTextField();
        actualField = createTextField();

        addField(leftPanel, "Performer Name", performerField);
        addField(leftPanel, "Scheduled Entrance (HH:mm)", scheduledField);
        addField(leftPanel, "Actual Entrance (HH:mm)", actualField);

        JButton addButton = createButton("ADD ENTRANCE", new Color(0, 190, 190));
        JButton updateButton = createButton("UPDATE SELECTED", new Color(40, 150, 220));
        JButton removeButton = createButton("REMOVE SELECTED", new Color(225, 85, 100));
        JButton clearButton = createButton("CLEAR ALL", new Color(110, 110, 150));
        JButton resetButton = createButton("RESET FIELDS", new Color(130, 110, 190));

        leftPanel.add(Box.createVerticalStrut(15));
        leftPanel.add(formTitle);
        leftPanel.add(Box.createVerticalStrut(15));
        leftPanel.add(addButton);
        leftPanel.add(Box.createVerticalStrut(10));
        leftPanel.add(updateButton);
        leftPanel.add(Box.createVerticalStrut(10));
        leftPanel.add(removeButton);
        leftPanel.add(Box.createVerticalStrut(10));
        leftPanel.add(clearButton);
        leftPanel.add(Box.createVerticalStrut(10));
        leftPanel.add(resetButton);

        statusLabel = new JLabel("Status: Ready");
        statusLabel.setForeground(Color.WHITE);
        statusLabel.setFont(new Font("Arial", Font.BOLD, 14));

        leftPanel.add(Box.createVerticalStrut(20));
        leftPanel.add(statusLabel);

        String[] columns = {
                "ID",
                "PERFORMER NAME",
                "SCHEDULED TIME",
                "ACTUAL TIME",
                "TIME DIFFERENCE",
                "STATUS"
        };

        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        table.setRowHeight(32);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.setSelectionBackground(new Color(35, 105, 190));
        table.setSelectionForeground(Color.WHITE);
        table.getTableHeader().setBackground(new Color(30, 75, 140));
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 12)
        );

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.getViewport().setBackground(new Color(18, 35, 70));
        scrollPane.setBorder(
                BorderFactory.createLineBorder(new Color(70, 170, 230), 2)
        );

        JPanel rightPanel = new JPanel(new BorderLayout(8, 8));
        rightPanel.setOpaque(false);

        JLabel inventoryTitle = new JLabel("PERFORMER ENTRANCE INVENTORY");
        inventoryTitle.setForeground(Color.WHITE);
        inventoryTitle.setFont(new Font("Arial", Font.BOLD, 19));

        rightPanel.add(inventoryTitle, BorderLayout.NORTH);
        rightPanel.add(scrollPane, BorderLayout.CENTER);

        JPanel lowerPanel = new JPanel(new BorderLayout());
        lowerPanel.setOpaque(false);
        lowerPanel.add(statusLabel, BorderLayout.CENTER);

        rightPanel.add(lowerPanel, BorderLayout.SOUTH);

        content.add(dashboard, BorderLayout.NORTH);
        content.add(leftPanel, BorderLayout.WEST);
        content.add(rightPanel, BorderLayout.CENTER);

        mainPanel.add(content, BorderLayout.CENTER);
        add(mainPanel);

        addButton.addActionListener(e -> addEntrance());
        updateButton.addActionListener(e -> updateEntrance());
        removeButton.addActionListener(e -> removeEntrance());
        clearButton.addActionListener(e -> clearAll());
        resetButton.addActionListener(e -> resetFields());

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                loadSelectedRow();
            }
        });
    }

    private JLabel createDashboardLabel(String title, String value) {
        JLabel label = new JLabel(
                "<html><center>" + title +
                "<br><br><font size='6'>" + value +
                "</font></center></html>",
                SwingConstants.CENTER
        );

        label.setOpaque(true);
        label.setBackground(new Color(30, 65, 140));
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Arial", Font.BOLD, 15));
        label.setBorder(
                BorderFactory.createLineBorder(new Color(50, 125, 210), 2)
        );

        return label;
    }

    private JTextField createTextField() {
        JTextField field = new JTextField();
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        field.setFont(new Font("Arial", Font.PLAIN, 14));
        return field;
    }

    private void addField(JPanel panel, String title, JTextField field) {
        JLabel label = new JLabel(title);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Arial", Font.BOLD, 13));

        panel.add(label);
        panel.add(Box.createVerticalStrut(5));
        panel.add(field);
        panel.add(Box.createVerticalStrut(15));
    }

    private JButton createButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        return button;
    }

    private String calculateStatus(String scheduled, String actual) {
        LocalTime scheduledTime = LocalTime.parse(scheduled, formatter);
        LocalTime actualTime = LocalTime.parse(actual, formatter);

        long difference = Duration.between(
                scheduledTime, actualTime
        ).toMinutes();

        // Handle entrances crossing midnight.
        if (difference < -720) {
            difference += 1440;
        } else if (difference > 720) {
            difference -= 1440;
        }

        if (difference == 0) {
            return "ON TIME";
        } else if (difference < 0) {
            return "EARLY";
        } else {
            return "LATE";
        }
    }

    private String calculateDifference(String scheduled, String actual) {
        LocalTime scheduledTime = LocalTime.parse(scheduled, formatter);
        LocalTime actualTime = LocalTime.parse(actual, formatter);

        long difference = Duration.between(
                scheduledTime, actualTime
        ).toMinutes();

        if (difference < -720) {
            difference += 1440;
        } else if (difference > 720) {
            difference -= 1440;
        }

        if (difference == 0) {
            return "0 minutes";
        }

        return Math.abs(difference) + " minutes " +
                (difference < 0 ? "early" : "late");
    }

    private boolean validateInputs() {
        if (performerField.getText().trim().isEmpty()) {
            showError("Please enter performer name.");
            return false;
        }

        try {
            LocalTime.parse(
                    scheduledField.getText().trim(), formatter
            );

            LocalTime.parse(
                    actualField.getText().trim(), formatter
            );

        } catch (Exception ex) {
            showError("Enter valid times in HH:mm format. Example: 09:30");
            return false;
        }

        return true;
    }

    private void addEntrance() {
        if (!validateInputs()) {
            return;
        }

        String name = performerField.getText().trim();
        String scheduled = scheduledField.getText().trim();
        String actual = actualField.getText().trim();

        String status = calculateStatus(scheduled, actual);
        String difference = calculateDifference(scheduled, actual);

        int id = model.getRowCount() + 1;

        model.addRow(new Object[]{
                id,
                name,
                scheduled,
                actual,
                difference,
                status
        });

        statusLabel.setText("Status: Entrance added successfully");
        updateDashboard();
        resetFields();
    }

    private void updateEntrance() {
        int row = table.getSelectedRow();

        if (row == -1) {
            showError("Please select an entrance to update.");
            return;
        }

        if (!validateInputs()) {
            return;
        }

        String name = performerField.getText().trim();
        String scheduled = scheduledField.getText().trim();
        String actual = actualField.getText().trim();

        model.setValueAt(name, row, 1);
        model.setValueAt(scheduled, row, 2);
        model.setValueAt(actual, row, 3);
        model.setValueAt(calculateDifference(scheduled, actual), row, 4);
        model.setValueAt(calculateStatus(scheduled, actual), row, 5);

        statusLabel.setText("Status: Entrance updated successfully");
        updateDashboard();
        resetFields();
    }

    private void removeEntrance() {
        int row = table.getSelectedRow();

        if (row == -1) {
            showError("Please select an entrance to remove.");
            return;
        }

        model.removeRow(row);

        for (int i = 0; i < model.getRowCount(); i++) {
            model.setValueAt(i + 1, i, 0);
        }

        statusLabel.setText("Status: Entrance removed");
        updateDashboard();
        resetFields();
    }

    private void clearAll() {
        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to remove all entrance records?",
                "Confirm Clear",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {
            model.setRowCount(0);
            statusLabel.setText("Status: All records cleared");
            updateDashboard();
            resetFields();
        }
    }

    private void resetFields() {
        performerField.setText("");
        scheduledField.setText("");
        actualField.setText("");
        table.clearSelection();
    }

    private void loadSelectedRow() {
        int row = table.getSelectedRow();

        if (row >= 0) {
            performerField.setText(model.getValueAt(row, 1).toString());
            scheduledField.setText(model.getValueAt(row, 2).toString());
            actualField.setText(model.getValueAt(row, 3).toString());
        }
    }

    private void updateDashboard() {
        int total = model.getRowCount();
        int onTime = 0;
        int early = 0;
        int late = 0;

        for (int i = 0; i < total; i++) {
            String status = model.getValueAt(i, 5).toString();

            switch (status) {
                case "ON TIME":
                    onTime++;
                    break;
                case "EARLY":
                    early++;
                    break;
                case "LATE":
                    late++;
                    break;
            }
        }

        totalLabel.setText(
                "<html><center>TOTAL ENTRANCES<br><br><font size='6'>" +
                total + "</font></center></html>"
        );

        onTimeLabel.setText(
                "<html><center>ON TIME<br><br><font size='6'>" +
                onTime + "</font></center></html>"
        );

        earlyLabel.setText(
                "<html><center>EARLY<br><br><font size='6'>" +
                early + "</font></center></html>"
        );

        lateLabel.setText(
                "<html><center>LATE<br><br><font size='6'>" +
                late + "</font></center></html>"
        );
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(
                this,
                message,
                "Input Validation",
                JOptionPane.WARNING_MESSAGE
        );
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Main application = new Main();
            application.setVisible(true);
        });
    }
}
