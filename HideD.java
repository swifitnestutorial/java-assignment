// Q18) WAP to create 2 button “HIDE” and “DISPLAY” and fire events on both using adopeter class.
import java.awt.*;
import java.awt.event.*;
 
public class HideD 
{
public static void main(String args[])
{
Frame f= new Frame("hide and display");
Button hide = new Button("Hide");
Button display = new Button("Display");

hide.setBounds(100,100,80,30);
display.setBounds(200,100,80,30);

f.add(hide);
f.add(display);

f.setSize(300,200);
f.setLayout(null);
f.setVisible(true);

hide.addActionListener(new ActionListener()
{
public void actionPerformed(ActionEvent e)
{
hide.setVisible(false);
display.setVisible(true);
}
});

display.addActionListener(new ActionListener()
{
public void actionPerformed(ActionEvent e)
{
display.setVisible(false);
hide.setVisible(true);
}
});
}}