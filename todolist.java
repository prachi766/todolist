import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

/**
 * A simple To-Do List application built with Java Swing.
 * This class creates the GUI and handles the application logic.
 */
public class ToDoListApp extends JFrame {

    // Core data model for the list
    private DefaultListModel<String> listModel;

    // UI Components
    private JList<String> taskList;
    private JTextField taskInputField;
    private JButton addButton;
    private JButton removeButton;
    private JButton clearButton;

    public ToDoListApp() {
        // --- 1. Frame Setup ---
        setTitle("Simple To-Do List");
        setSize(400, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center the frame on the screen

        // --- 2. Initialize Data Model ---
        listModel = new DefaultListModel<>();

        // --- 3. Initialize UI Components ---
        taskList = new JList<>(listModel);
        taskInputField = new JTextField(20);
        addButton = new JButton("Add Task");
        removeButton = new JButton("Remove Selected");
        clearButton = new JButton("Clear All");

        // --- 4. Layout Panels ---
        // Main panel with a border for padding
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        // Input panel for text field and add button
        JPanel inputPanel = new JPanel(new BorderLayout(5, 5));
        inputPanel.add(new JLabel("New Task:"), BorderLayout.WEST);
        inputPanel.add(taskInputField, BorderLayout.CENTER);
        inputPanel.add(addButton, BorderLayout.EAST);

        // Button panel for remove and clear actions
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.add(removeButton);
        buttonPanel.add(clearButton);

        // --- 5. Add Components to Main Panel ---
        // The list will be scrollable
        mainPanel.add(new JScrollPane(taskList), BorderLayout.CENTER);
        mainPanel.add(inputPanel, BorderLayout.NORTH);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        // --- 6. Add Main Panel to Frame ---
        add(mainPanel);

        // --- 7. Add Action Listeners ---
        addListeners();
    }

    /**
     * Wires up the event listeners for the buttons and text field.
     */
    private void addListeners() {
        // ActionListener for the "Add Task" button
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addTask();
            }
        });

        // Add a KeyListener to the input field to allow adding tasks by pressing Enter
        taskInputField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    addTask();
                }
            }
        });

        // ActionListener for the "Remove Selected" button
        removeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                removeSelectedTask();
            }
        });

        // ActionListener for the "Clear All" button
        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearAllTasks();
            }
        });
    }

    /**
     * Gets text from the input field and adds it to the list model if it's not empty.
     */
    private void addTask() {
        String task = taskInputField.getText().trim();
        if (!task.isEmpty()) {
            listModel.addElement(task);
            taskInputField.setText(""); // Clear the input field after adding
            taskInputField.requestFocusInWindow(); // Set focus back to the input field
        } else {
            JOptionPane.showMessageDialog(this, "Task cannot be empty.", "Warning", JOptionPane.WARNING_MESSAGE);
        }
    }

    /**
     * Removes the currently selected task from the list.
     */
    private void removeSelectedTask() {
        int selectedIndex = taskList.getSelectedIndex();
        if (selectedIndex != -1) { // -1 means no item is selected
            listModel.remove(selectedIndex);
        } else {
            JOptionPane.showMessageDialog(this, "Please select a task to remove.", "Info", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    /**
     * Clears all tasks from the list after confirming with the user.
     */
    private void clearAllTasks() {
        if (!listModel.isEmpty()) {
            int response = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to clear all tasks?",
                    "Confirm Clear",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE
            );
            if (response == JOptionPane.YES_OPTION) {
                listModel.clear();
            }
        }
    }

    /**
     * The main entry point for the application.
     * Ensures the GUI is created on the Event Dispatch Thread.
     * @param args Command line arguments (not used).
     */
    public static void main(String[] args) {
        // Swing applications should be run on the Event Dispatch Thread (EDT)
        // for thread safety.
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new ToDoListApp().setVisible(true);
            }
        });
    }
}
