// Q10)WAP to create following GUI using getActionCommand method.
import java.awt.*;
import java.awt.event.*;
 public class Simplecall extends Frame implements ActionListener
{
TextField t1,t2;
Button b1,b2;

Simplecall()
{
Label l1=new Label(“enter first number”);
Label l3 = new Label(“result”);

t1=new TextField(10);
t2=new TextField(10);


b1=new Button(“square”);
b2=new Button(“cube”);

setLayout(new FlowLayout());


add(l1);add(l3);
add(b1);
add(b2);add(t1);add(t2);

//register events
b1.addActionListener(this);
b2.addActionListener(this);

setTitle(“square and cube”);
setSize(300,200);
setVisible(true);
}
public void actionPerformed(ActionEvent e)
{
int num1=Integer.parseInt(t1.getText());
int result=0;

String command = e.getActionCommand();

if(command.equals(“square”))
result=num1*num1;
else if(command.equals(“cube”))
result=num1*num1*num1;

//display result
t2.setText(String.valueOf(result));;
}
public static void main(String args[])
{
new Simplecall();
}
}