// Q20)By using getActionCommand
import java.awt.*;
import java.awt.event.*;
 public class MultSub
{
public static void main(String args[])
{
Frame f = new Frame("Simple Cal");
TextField t1,t2,t3;
Button b1,b2,b3,b4,b5;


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


t1.setBounds(60,60,100,30);
t2.setBounds(60,100,100,30);
t3.setBounds(60,140,100,30);

b1.setBounds(30,200,40,30);
b2.setBounds(80,200,40,30);
b3.setBounds(130,200,40,30);
b4.setBounds(180,200,40,30);
b5.setBounds(230,200,40,30);

f.add(l1);f.add(l2);f.add(l3);
f.add(b1);
f.add(b2);f.add(b3);f.add(b4);
f.add(b5);
f.add(t1);f.add(t2);f.add(t3);



f.setSize(300,200);
f.setVisible(true);
f.setLayout(null);


ActionListener al = new ActionListener()
{
public void actionPerformed(ActionEvent e)
{
try
{
int n1=Integer.parseInt(t1.getText());
int n2=Integer.parseInt(t2.getText());
int res=0;
String sc =e.getActionCommand();
if(sc.equals("+"))
res=n1+n2;
else if(sc.equals("-"))
res=n1-n2;
else if(sc.equals("*"))
res=n1*n2;
else if(sc.equals("/"))
res=n1/n2;
else if(sc.equals("%"))
res=n1%n2;

t3.setText(String.valueOf(res));
}
catch(Exception ex)
{
t3.setText("error");
}
}
};
b1.addActionListener(al);
b2.addActionListener(al);
b3.addActionListener(al);
b4.addActionListener(al);
b5.addActionListener(al);
}
}