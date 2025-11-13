// Q21 write a program to  create following GUI,use Extarnal Event Firing
import java.awt.*;
import java.awt.event.*;

// Main class
public class ColorFrame {
    public static void main(String args[]) {
        Frame f = new Frame("Color Frame");

        Button b1 = new Button("Green");
        Button b2 = new Button("Red");
        Button b3 = new Button("Yellow");

        f.setLayout(new FlowLayout());
        f.add(b1);
        f.add(b2);
        f.add(b3);

        f.setSize(300, 200);
        f.setVisible(true);

        // Create object of adapter class and pass frame & buttons
        ColorHandler ch = new ColorHandler(f, b1, b2, b3);

        // Add adapter (listener) to buttons
        b1.addActionListener(ch);
        b2.addActionListener(ch);
        b3.addActionListener(ch);

        // Close frame
        f.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                f.dispose();
            }
        });
    }
}

// Adapter class
class ColorHandler extends MouseAdapter implements ActionListener {
    Frame f;
    Button b1, b2, b3;

    ColorHandler(Frame f, Button b1, Button b2, Button b3) {
        this.f = f;
        this.b1 = b1;
        this.b2 = b2;
        this.b3 = b3;
    }

    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();

        if (src == b1)
            f.setBackground(Color.green);
        else if (src == b2)
            f.setBackground(Color.red);
        else if (src == b3)
            f.setBackground(Color.yellow);
    }
}