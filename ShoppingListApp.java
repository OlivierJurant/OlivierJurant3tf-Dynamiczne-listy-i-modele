import javax.swing.*;

public class ShoppingListApp extends JFrame {
    private JTextField itemInput;
    private JPanel panel1;
    private JButton addButton;
    private JScrollPane scrollPane;
    private JList<String> itemsList;
    private JButton deleteButton;

    private DefaultListModel<String> listModel = new DefaultListModel<>();

    public ShoppingListApp() {
        setContentPane(panel1);

        setTitle("ShoppingListApp");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setVisible(true);
        itemsList.setModel(listModel);
        addButton.addActionListener(e -> {
            String text = itemInput.getText().trim();

            if (!text.isEmpty()) {
                listModel.addElement(text);
                itemInput.setText("");
            }
        });
        deleteButton.addActionListener(e -> {
            int selectedIndex = itemsList.getSelectedIndex();

            if (selectedIndex != -1) {
                listModel.remove(selectedIndex);
            } else {
                JOptionPane.showMessageDialog(this,
                        "Nie zaznaczyłeś elementu!");
            }
        });
    }
    public static void main(String Args[]) {
        new ShoppingListApp();
    }
}
