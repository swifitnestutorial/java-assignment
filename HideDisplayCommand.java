// Q5) WAP to create 2 button “HIDE” and “DISPLAY” and fire events on both using within class.(by using getActionCommand).
import java.awt.*;
import java.awt.event.*;

public class HideDisplayCommand extends Frame implements ActionListener {
    Button hideBtn, displayBtn;
    Label message;

    HideDisplayCommand() {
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
        
        // Frame settings
        setTitle("Hide and Display using getActionCommand()");
        setSize(300, 200);
        setVisible(true);
    }

    // Handle button actions using getActionCommand()
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand(); // Get button text

        if (command.equals("Hide")) {
            message.setVisible(false);
        } else if (command.equals("Display")) {
            message.setVisible(true);
        }
    }

    // Main method
    public static void main(String[] args) {
        new HideDisplayCommand();
    }
}
