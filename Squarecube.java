// Q23) write a program  to create following GUI using External Event Firing
import java.awt.*;
import java.awt.event.*;
 public class Squarecube {
public static void main(String args[])
{
Frame f = new Frame("square and cube");
TextField t1,t2;
Button b1,b2;


Label l1=new Label("enter first number");
Label l3 = new Label("result");

t1=new TextField(10);
t2=new TextField(10);


b1=new Button("square");
b2=new Button("cube");

f.setLayout(new FlowLayout());


f.add(l1);f.add(l3);
f.add(b1);
f.add(b2);f.add(t1);f.add(t2);


f.setTitle("square and cube");
f.setSize(300,200);
f.setVisible(true);


ActionListener al=new ActionListener()
{
public void actionPerformed(ActionEvent e)
{
int num1=Integer.parseInt(t1.getText());
int result=0;

Object sc=e.getSource();

if(sc==b1)
{
result=num1*num1;
}
else if(sc==b2)
{
result=num1*num1*num1;
}

//display result
t2.setText(String.valueOf(result));;
}
};
b2.addActionListener(al);
}
}