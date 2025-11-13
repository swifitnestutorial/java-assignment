// WAP to create the following GUI.
// Title:Arithmetic operation.
//  Source code:
import java.awt.*;
import java.awt.event.*;

// Parent class (Frame)
class ArithmeticFrame extends Frame implements ActionListener {
    Label l1, l2, l3;
    TextField t1, t2, t3;
    Button b1, b2, b3, b4, b5;

    ArithmeticFrame() {
        // Title
        setTitle("Arithmetic Operation");
        setLayout(new FlowLayout());

        // Components
        l1 = new Label("Enter first no:");
        l2 = new Label("Enter second no:");
        l3 = new Label("Result:");

        t1 = new TextField(10);
        t2 = new TextField(10);
        t3 = new TextField(10);
        t3.setEditable(false);

        b1 = new Button("+");
        b2 = new Button("-");
        b3 = new Button("*");
        b4 = new Button("/");
        b5 = new Button("%");

        // Add components to frame
        add(l1); add(t1);
        add(l2); add(t2);
        add(l3); add(t3);
        add(b1); add(b2); add(b3); add(b4); add(b5);

        // Register event
        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);
        b5.addActionListener(this);

        // Frame settings
        setSize(250, 250);
        setVisible(true);
    }

    // Action handling
    public void actionPerformed(ActionEvent e) {
        double n1 = Double.parseDouble(t1.getText());
        double n2 = Double.parseDouble(t2.getText());
        double result = 0;

        if (e.getSource() == b1)
            result = n1 + n2;
        else if (e.getSource() == b2)
            result = n1 - n2;
        else if (e.getSource() == b3)
            result = n1 * n2;
        else if (e.getSource() == b4)
            result = n1 / n2;
        else if (e.getSource() == b5)
            result = n1 % n2;

        t3.setText(String.valueOf(result));
    }
}

// Child class (main)
public class ArithmeticOperation {
    public static void main(String[] args) {
        new ArithmeticFrame();
    }
}
