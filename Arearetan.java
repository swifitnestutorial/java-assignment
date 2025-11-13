// Q 25) write a program to create following GUI EXTERNAL EVENT FIRING
import java.awt.*;
import java.awt.event.*;
 public class  Arearetan 
{
public static void main(String args[])
{
Frame f = new Frame("areas");
TextField t1,t2;
Button b1,b2,b3;
 

Label l1=new Label("enter first number");
Label l3 = new Label("result");

t1=new TextField(10);
t2=new TextField(10);


b1=new Button("areac");
b2=new Button("areat");
b3=new Button("arearec");

f.setLayout(new FlowLayout());


f.add(l1);f.add(l3);
f.add(b1);f.add(b3);
f.add(b2);f.add(t1);f.add(t2);



f.setSize(300,200);
f.setVisible(true);

ActionListener al = new ActionListener()
{

public void actionPerformed(ActionEvent e)
{
int num1=Integer.parseInt(t1.getText());
int result=0;

String sc=e.getActionCommand();

if(sc.equals("areac"))
{
result=22/7*num1*num1;
}
else if(sc.equals("areat"))
{
result=1/2*num1*num1;
}
else if(sc.equals("arearec"))
{
result=num1*num1;
}
t2.setText(String.valueOf(result));
}
};


b1.addActionListener(al);
b2.addActionListener(al);
b3.addActionListener(al);
}
}