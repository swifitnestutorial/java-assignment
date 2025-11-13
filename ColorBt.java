// Q9)	WAP to create following GUI and using getSource within class.
import java.awt.*;
import java.awt.event.*;

public class ColorBt extends Frame implements ActionListener
{
Button b1,b2,b3;

ColorBt()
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
Object sc = e.getSource();
if(sc==b1)
{
setBackground(Color.green);
}
else if(sc==b2)
{
setBackground(Color.red);
}
else if(sc==b3)
{
setBackground(Color.yellow);
}

}
public static void main(String args[])
{
new ColorBt();
}
}