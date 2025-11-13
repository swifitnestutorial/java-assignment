//Q3) WAP to perform action on button which display the welcome message text.
// Source code:
import java.awt.*;
import java.awt.event.*;

public class ButtonExample extends Frame implements ActionListener {
    Label label;
    Button button;

    ButtonExample() {
        // Create components
        label = new Label("Click the button to see message");
        button = new Button("Click Me");

        // Set layout
        setLayout(new FlowLayout());

        // Add components to frame
        add(label);
        add(button);

        // Register listener
        button.addActionListener(this);

        // Frame settings
        setTitle("Welcome Message Example");
        setSize(300, 150);
        setVisible(true);
    }

    // Handle button click event
    public void actionPerformed(ActionEvent e) {
        label.setText("Welcome to Java AWT!");
    }

    public static void main(String[] args) {
        new ButtonExample();
    }
}
