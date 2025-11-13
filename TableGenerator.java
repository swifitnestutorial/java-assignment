// Q 27) WAP to create GUI for make a table by using adptor class and getActionCommand ().
import java.awt.*;
import java.awt.event.*;

public class TableGenerator extends Frame {
    TextField t1;
    TextArea ta;
    Button b1;

    TableGenerator() {
        setLayout(new FlowLayout());

        Label l1 = new Label("Enter any no:");
        t1 = new TextField(10);
        b1 = new Button("Generate Table");
        ta = new TextArea(10, 20);

        add(l1);
        add(t1);
        add(b1);
        add(ta);

        // Using adapter class for window closing
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        // Using anonymous class for ActionListener
        b1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String cmd = e.getActionCommand();  // get button command
                if (cmd.equals("Generate Table")) {
                    ta.setText(""); // clear previous text
                    try {
                        int n = Integer.parseInt(t1.getText());
                        for (int i = 1; i <= 10; i++) {
                            ta.append(n + " x " + i + " = " + (n * i) + "\n");
                        }
                    } catch (NumberFormatException ex) {
                        ta.setText("Please enter a valid number!");
                    }
                }
            }
        });

        setTitle("Table Generator");
        setSize(300, 300);
        setVisible(true);
    }

    public static void main(String[] args) {
        new TableGenerator();
    }
}