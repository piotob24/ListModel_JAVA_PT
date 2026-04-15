import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ToDoApp extends JFrame {
    private JPanel mainPanel;
    private JTextField taskInput;
    private JButton addButton;
    private JButton deleteButton;
    private JList<String> taskList;
    private JLabel counterLabel;

    private DefaultListModel<String> listModel;

    public ToDoApp() {
        setTitle("Menedżer Zadań");
        setContentPane(mainPanel);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);

        listModel = new DefaultListModel<>();
        taskList.setModel(listModel);

        addButton.addActionListener(e -> addTask());
        taskInput.addActionListener(e -> addTask());
        deleteButton.addActionListener(e -> removeSelectedTask());

        taskList.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    removeSelectedTask();
                }
            }
        });
        updateCounter();

        setVisible(true);
    }

    private void addTask() {
        String text = taskInput.getText().trim();

        if (!text.isEmpty()) {
            listModel.addElement(text);
            taskInput.setText("");
            updateCounter();
        } else {
            JOptionPane.showMessageDialog(this, "Zadanie nie może być puste!");
        }
    }

    private void removeSelectedTask() {
        int index = taskList.getSelectedIndex();

        if (index != -1) {
            listModel.remove(index);
            updateCounter();
        } else {
            JOptionPane.showMessageDialog(this, "Wybierz zadanie!");
        }
    }

    private void updateCounter() {
        counterLabel.setText("Liczba zadań: " + listModel.getSize());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ToDoApp::new);
    }
}