// Q8) WAP to create following GUI and using getActionCommand within class.
import java.awt.*;
import java.awt.event.*;

public class ColorB extends Frame implements ActionListener
{
Button b1,b2,b3;

ColorB()
{

b1=new Button(“Green”);
b2=new Button(“red”);
b3=new Button(“yellow”);

setLayout( new FlowLayout());

add(b1);add(b2);add(b3);

b1.addActionListener(this);
b2.addActionListener(this);
b3.addActionListener(this);

setTitle(“colors”);
setSize(300,200);
setVisible(true);
}


public void actionPerformed(ActionEvent e)
{
String comm=e.getActionCommand();
if(comm.equals(“green”))
{
setBackground(Color.green);
}
else if(comm.equals(“red”))
{
setBackground(Color.red);
}
else if(comm.equals(“yellow”))
{
setBackground(Color.yellow);
}
}
public static void main(String args[])
{
new ColorB();
}
}