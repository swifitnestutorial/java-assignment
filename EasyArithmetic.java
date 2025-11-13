// Q 29) WAP to create a simple calculator using outside exception handling class.
import java.awt.*;
import java.awt.event.*;

// Outside Exception Class
class MyException extends Exception {
    MyException(String msg) {
        super(msg);
    }
}

public class EasyArithmetic extends Frame implements ActionListener {
    TextField t1, t2, t3;
    Button b1, b2, b3, b4, b5;
    Label l1, l2, l3;

    EasyArithmetic() {
        setLayout(new FlowLayout());

        l1 = new Label("Enter first no:");
        t1 = new TextField(10);
        l2 = new Label("Enter second no:");
        t2 = new TextField(10);
        l3 = new Label("Result:");
        t3 = new TextField(10);
        t3.setEditable(false);

        b1 = new Button("+");
        b2 = new Button("-");
        b3 = new Button("*");
        b4 = new Button("/");
        b5 = new Button("%");

        add(l1); add(t1);
        add(l2); add(t2);
        add(l3); add(t3);
        add(b1); add(b2); add(b3); add(b4); add(b5);

        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);
        b5.addActionListener(this);

        // Close window
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        setTitle("Arithmetic Operation");
        setSize(300, 300);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();
        try {
            int a = Integer.parseInt(t1.getText());
            int b = Integer.parseInt(t2.getText());
            int r = 0;

            if (cmd.equals("+")) r = a + b;
            else if (cmd.equals("-")) r = a - b;
            else if (cmd.equals("*")) r = a * b;
            else if (cmd.equals("/")) {
                if (b == 0) throw new MyException("Divide by zero!");
                r = a / b;
            } else if (cmd.equals("%")) {
                if (b == 0) throw new MyException("Mod by zero!");
                r = a % b;
            }

            t3.setText(String.valueOf(r));
        } 
        catch (NumberFormatException ex) {
            t3.setText("Enter numbers only!");
        } 
        catch (MyException ex) {
            t3.setText(ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new EasyArithmetic();
    }
}