// Q24 write a program above by using adapter class  
import java.awt.*;
import java.awt.event.*;
 public class Squarecube1 {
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

String sc=e.getActionCommand();

if(sc.equals("square"))
{
result=num1*num1;
}
else if(sc.equals("cube"))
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