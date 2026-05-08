import javax.swing.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class MenedzerZadan  extends JFrame{
    private JPanel jmenedzer;
    private JTextField taskInput;
    private JScrollPane scrollPane;
    private JList tasksList;
    private JButton addButton;
    private JLabel countingLabel;
    private DefaultListModel<String> listModel = new DefaultListModel<>();

    public MenedzerZadan() {
        setContentPane(jmenedzer);


        setTitle("Menedzer Zadan");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);


        tasksList.setModel(listModel);
        tasksList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        updateCounter();
        addButton.addActionListener(e -> {
            String text = taskInput.getText();
            if (!text.isEmpty()) {
                listModel.addElement(text);
                taskInput.setText(""); // Czyszczenie pola po dodaniu
                updateCounter();
            }
        });
        tasksList.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int index = tasksList.locationToIndex(e.getPoint());

                    if (index != -1) {
                        listModel.remove(index);
                        updateCounter();
                    }
                }
            }
        });

        setVisible(true);
    }
    private void updateCounter() {
        countingLabel.setText("Liczba zadań: " + listModel.getSize());
    }

    public static void main(String[] args) {
        new MenedzerZadan();
    }
}
