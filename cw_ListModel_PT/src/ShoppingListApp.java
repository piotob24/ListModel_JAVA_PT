import javax.swing.*;

public class ShoppingListApp extends JFrame {
    private JPanel mainPanel;
    private JTextField itemInput;
    private JButton addButton;
    private JButton deleteButton;
    private JList<String> itemsList;

    private DefaultListModel<String> listModel;

    public ShoppingListApp() {
        setTitle("Lista zakupów");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(340, 340);
        setLocationRelativeTo(null);
        setContentPane(mainPanel);

        listModel = new DefaultListModel<>();
        itemsList.setModel(listModel);

        addButton.addActionListener(e -> {
            String text = itemInput.getText().trim();

            if (!text.isEmpty()) {
                listModel.addElement(text);
                itemInput.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Wpisz nazwę produktu!");
            }
        });

        deleteButton.addActionListener(e -> {
            int selectedIndex = itemsList.getSelectedIndex();

            if (selectedIndex != -1) {
                listModel.remove(selectedIndex);
            } else {
                JOptionPane.showMessageDialog(this, "Wybierz element do usunięcia!");
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new ShoppingListApp();
    }
}