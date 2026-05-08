import javax.swing.*;

public class MyForm extends JFrame {
    private DefaultListModel<String> listModel;
    private JList myjlist;
    private JPanel panel1;
    private JTextField inputField;
    private JButton addButton;
    private JLabel label1;

    public MyForm() {
        setContentPane(panel1);

        setTitle("MyForm");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setVisible(true);
        listModel = new DefaultListModel<>();
        myjlist.setModel(listModel); // Powiązanie modelu z komponentem wizualnym
        addButton.addActionListener(e -> {
            String text = inputField.getText();
            if (!text.isEmpty()) {
                listModel.addElement(text);
                inputField.setText(""); // Czyszczenie pola po dodaniu
            }
        });
    }
    public static void main(String Args[]) {
        new MyForm();
    }

}