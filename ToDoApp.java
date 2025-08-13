import javax.swing.*;
import java.awt.*;

public class ToDoApp extends JFrame {
    private DefaultListModel<String> taskListModel;
    private JList<String> taskList;
    private JTextField taskInputField;
    private JButton addButton, deleteButton;

    // Theme Colors
    private final Color PRIMARY_PURPLE = new Color(61, 14, 76);
    private final Color DARK_BG = new Color(45, 40, 62);
    private final Color MID_GRAY = new Color(86, 79, 111);
    private final Color DARK_GRAY = new Color(76, 73, 93);
    private final Color LIGHT_GRAY = new Color(209, 215, 224);
    private final Color WHITE = Color.WHITE;

    public ToDoApp() {
        setTitle("To-Do List App");
        setSize(420, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(DARK_BG); // Main background

        // ====== Input Panel ======
        JPanel inputPanel = new JPanel(new FlowLayout());
        inputPanel.setBackground(DARK_BG);
        taskInputField = new JTextField(18);
        taskInputField.setBackground(LIGHT_GRAY);
        taskInputField.setForeground(Color.BLACK);
        taskInputField.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        addButton = new JButton("Add Task");
        addButton.setBackground(PRIMARY_PURPLE);
        addButton.setForeground(WHITE);
        addButton.setFocusPainted(false);

        inputPanel.add(taskInputField);
        inputPanel.add(addButton);
        add(inputPanel, BorderLayout.NORTH);

        // ====== Task List Panel ======
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBackground(MID_GRAY);
        centerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel titleLabel = new JLabel("Tasks In Todo List", SwingConstants.CENTER);
        titleLabel.setOpaque(true);
        titleLabel.setBackground(PRIMARY_PURPLE);
        titleLabel.setForeground(WHITE);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        centerPanel.add(titleLabel, BorderLayout.NORTH);

        taskListModel = new DefaultListModel<>();
        taskList = new JList<>(taskListModel);
        taskList.setBackground(MID_GRAY);
        taskList.setForeground(WHITE);
        taskList.setFont(new Font("Arial", Font.PLAIN, 14));
        taskList.setSelectionBackground(PRIMARY_PURPLE);
        taskList.setSelectionForeground(WHITE);

        JScrollPane scrollPane = new JScrollPane(taskList);
        scrollPane.setBorder(BorderFactory.createLineBorder(DARK_GRAY));
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        add(centerPanel, BorderLayout.CENTER);

        // ====== Delete Button ======
        JPanel bottomPanel = new JPanel(new FlowLayout());
        bottomPanel.setBackground(DARK_BG);
        deleteButton = new JButton("Delete Task");
        deleteButton.setBackground(DARK_GRAY);
        deleteButton.setForeground(WHITE);
        deleteButton.setFocusPainted(false);
        deleteButton.setEnabled(false);
        bottomPanel.add(deleteButton);
        add(bottomPanel, BorderLayout.SOUTH);

        // ====== Event Listeners ======
        addButton.addActionListener(e -> addTask());
        taskInputField.addActionListener(e -> addTask());
        deleteButton.addActionListener(e -> deleteTask());
        taskList.addListSelectionListener(e -> deleteButton.setEnabled(!taskList.isSelectionEmpty()));
    }

    private void addTask() {
        String task = taskInputField.getText().trim();
        if (!task.isEmpty()) {
            taskListModel.addElement(task);
            taskInputField.setText("");
        } else {
            JOptionPane.showMessageDialog(this, "Task cannot be empty!", "Warning", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void deleteTask() {
        int selectedIndex = taskList.getSelectedIndex();
        if (selectedIndex != -1) {
            taskListModel.remove(selectedIndex);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ToDoApp().setVisible(true);
        });
    }
}
