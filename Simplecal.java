// Q7) WAP  above by using getActionCommand.
import java.awt.*;
import java.awt.event.*;
 public class Simplecal extends Frame implements ActionListener
{
TextField t1,t2,t3;
Button b1,b2,b3,b4,b5;

Simplecal()
{
Label l1=new Label("enter first number");
Label l2=new Label("enter second number");
Label l3 = new Label("result");

t1=new TextField(10);
t2=new TextField(10);
t3=new TextField(10);

b1=new Button("+");
b2=new Button("-");
b3=new Button("*");
b4=new Button("/");
b5=new Button("%");
setLayout(new FlowLayout());


add(l1);add(l2);add(l3);
add(b1);
add(b2);add(b3);add(b4);
add(b5);
add(t1);add(t2);add(t3);

//register events
b1.addActionListener(this);
b2.addActionListener(this);
b3.addActionListener(this);
b4.addActionListener(this);
b5.addActionListener(this);


setTitle("simpleCal");
setSize(300,200);
setVisible(true);
}
public void actionPerformed(ActionEvent e)
{
int num1=Integer.parseInt(t1.getText());
int num2=Integer.parseInt(t2.getText());
int result=0;

String command = e.getActionCommand();

if(command.equals("+"))
result=num1+num2;
else if(command.equals("-"))
result=num1-num2;
else if(command.equals("*"))
result=num1*num2;
else if(command.equals("/"))
result=num1/num2;
else if(command.equals("%"))
result=num1%num2;

//display result
t3.setText(String.valueOf(result));;
}
public static void main(String args[])
{
new Simplecal();
}
}