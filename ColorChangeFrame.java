//Q 30) WAP in AWT to create a following GUI by using outside exception handling class.
import java.awt.*;
import java.awt.event.*;

// Main class
class ColorChangeFrame extends Frame implements ActionListener {
    Button b1, b2, b3;

    ColorChangeFrame() {
        // Create Buttons
        b1 = new Button("Green");
        b2 = new Button("Red");
        b3 = new Button("Yellow");

        // Set Layout
        setLayout(new FlowLayout());

        // Add Buttons
        add(b1);
        add(b2);
        add(b3);

        // Add ActionListener
        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);

        // Frame Settings
        setSize(300, 200);
        setTitle("Color Change Frame");
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        try {
            String cmd = e.getActionCommand(); // Get button name

            if (cmd.equals("Green"))
                setBackground(Color.GREEN);
            else if (cmd.equals("Red"))
                setBackground(Color.RED);
            else if (cmd.equals("Yellow"))
                setBackground(Color.YELLOW);
            else
                throw new ColorException("Invalid color command!"); // Custom exception
        } 
        catch (ColorException ex) {
            ex.displayError(); // Call method from outside class
        }
    }

    public static void main(String[] args) {
        new ColorChangeFrame();
    }
}

// Outside exception handling class
class ColorException extends Exception {
    String msg;

    ColorException(String m) {
        msg = m;
    }

    void displayError() {
        System.out.println("Error: " + msg);
    }
}
