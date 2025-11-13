// WAP to create square and cube.
import java.awt.*;
import java.awt.event.*;

// Main class
public class SquareCubeExample extends Frame {
    TextField t1, t2;
    Button b1, b2;

    SquareCubeExample() {
        setLayout(new FlowLayout());

        Label l1 = new Label("Enter Number:");
        t1 = new TextField(10);
        t2 = new TextField(15);
        t2.setEditable(false);

        b1 = new Button("Square");
        b2 = new Button("Cube");

        add(l1);
        add(t1);
        add(b1);
        add(b2);
        add(t2);

        // Register outside class for event handling
        MyHandler handler = new MyHandler(this);
        b1.addActionListener(handler);
        b2.addActionListener(handler);

        setSize(300, 200);
        setTitle("Square and Cube");
        setVisible(true);
    }

    public static void main(String[] args) {
        new SquareCubeExample();
    }
}

// Outside class for event handling
class MyHandler implements ActionListener {
    SquareCubeExample obj;

    MyHandler(SquareCubeExample obj) {
        this.obj = obj;
    }

    public void actionPerformed(ActionEvent e) {
        try {
            int num = Integer.parseInt(obj.t1.getText());
            String command = e.getActionCommand();

            if (command.equals("Square")) {
                int sq = num * num;
                obj.t2.setText("Square = " + sq);
            } else if (command.equals("Cube")) {
                int cube = num * num * num;
                obj.t2.setText("Cube = " + cube);
            }
        } catch (Exception ex) {
            obj.t2.setText("Invalid Input!");
        }
    }
}
Output:
 
 32: WAP to create GUI for area.
Source code:
import java.awt.*;
import java.awt.event.*;

class AreaCalculator extends Frame implements ActionListener {
    Label l1, l2, l3, l4;
    TextField t1, t2, t3, result;
    Button bCircle, bTriangle, bRectangle;

    AreaCalculator() {
        setLayout(null);

        l1 = new Label("Enter Radius / Length:");
        l1.setBounds(50, 50, 150, 30);
        add(l1);

        t1 = new TextField();
        t1.setBounds(220, 50, 100, 30);
        add(t1);

        l2 = new Label("Enter Breadth / Base:");
        l2.setBounds(50, 100, 150, 30);
        add(l2);

        t2 = new TextField();
        t2.setBounds(220, 100, 100, 30);
        add(t2);

        l3 = new Label("Enter Height:");
        l3.setBounds(50, 150, 150, 30);
        add(l3);

        t3 = new TextField();
        t3.setBounds(220, 150, 100, 30);
        add(t3);

        bCircle = new Button("Circle");
        bCircle.setBounds(50, 200, 80, 30);
        add(bCircle);
        bCircle.addActionListener(this);

        bTriangle = new Button("Triangle");
        bTriangle.setBounds(150, 200, 80, 30);
        add(bTriangle);
        bTriangle.addActionListener(this);

        bRectangle = new Button("Rectangle");
        bRectangle.setBounds(250, 200, 80, 30);
        add(bRectangle);
        bRectangle.addActionListener(this);

        l4 = new Label("Area:");
        l4.setBounds(50, 250, 100, 30);
        add(l4);

        result = new TextField();
        result.setBounds(220, 250, 100, 30);
        add(result);

        setTitle("Area Calculator");
        setSize(400, 350);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();

        try {
            double a = Double.parseDouble(t1.getText());
            double b = Double.parseDouble(t2.getText());
            double c = Double.parseDouble(t3.getText());
            double area = 0;

            if (cmd.equals("Circle")) {
                area = 3.14 * a * a;
            } else if (cmd.equals("Triangle")) {
                area = 0.5 * b * c;
            } else if (cmd.equals("Rectangle")) {
                area = a * b;
            }
            result.setText(String.valueOf(area));
        } catch (Exception ex) {
            result.setText("Invalid Input");
        }
    }

    public static void main(String args[]) {
        new AreaCalculator();
    }
}
 
