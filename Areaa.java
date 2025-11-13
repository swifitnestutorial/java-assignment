// Q12)
import java.awt.*;
import java.awt.event.*;
 public class  Areaa extends Frame implements ActionListener
{
TextField t1,t2;
Button b1,b2,b3;
 
Areaa()

{
Label l1=new Label("enter first number");
Label l3 = new Label("result");

t1=new TextField(10);
t2=new TextField(10);


b1=new Button("areac");
b2=new Button("areat");
b3=new Button("arearec");

setLayout(new FlowLayout());


add(l1);add(l3);
add(b1);add(b3);
add(b2);add(t1);add(t2);

//register events
b1.addActionListener(this);
b2.addActionListener(this);
b3.addActionListener(this);

setTitle("area,circe,rectangle,triangle");
setSize(300,200);
setVisible(true);
}
public void actionPerformed(ActionEvent e)
{
int num1=Integer.parseInt(t1.getText());
int result=0;

Object sc=e.getSource();

if(sc==b1)
{
result=22/7*num1*num1;
}
else if(sc==b2)
{
result=1/2*num1*num1;
}
else if(sc==b3)
{
result=num1*num1;
}

//display result
t2.setText(String.valueOf(result));;
}
public static void main(String args[])
{
new  Areaa();
}
}