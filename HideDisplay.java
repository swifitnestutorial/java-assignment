// Q4) WAP to create 2 button “HIDE” and “DISPLAY” and fire events on both using within class.
// Source code:
import java.awt.*;
import java.awt.event.*;

public class HideDisplay extends Frame implements ActionListener {
    Button hideBtn, displayBtn;
    Label message;

    HideDisplay() {
        // Create buttons
        hideBtn = new Button("Hide");
        displayBtn = new Button("Display");
        
        // Create label
        message = new Label("Welcome to Java AWT!");
        
        // Set layout
        setLayout(new FlowLayout());
        
        // Add components
        add(message);
        add(hideBtn);
        add(displayBtn);
        
        // Register event listener
        hideBtn.addActionListener(this);
        displayBtn.addActionListener(this);
        
        // Frame properties
        setTitle("Hide and Display Example");
        setSize(300, 200);
        setVisible(true);
    }

    // Event handling within class
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == hideBtn) {
            message.setVisible(false);
        } else if (e.getSource() == displayBtn) {
            message.setVisible(true);
        }
    }

    // Main method
    public static void main(String[] args) {
        new HideDisplay();
    }
}
