// Q16	WAP to print following output.
import java.awt.*;
import java.awt.event.*;
 public class SimpleTab extends Frame implements ActionListener
{
TextField t1;
TextArea t3;
Button b1;

SimpleTab()
{
Label l1=new Label("enter first number");

t1=new TextField(10);

t3=new TextArea(20,10);

b1=new Button("gtable");
setLayout(new FlowLayout());


add(l1);
add(b1);

add(t1);add(t3);

//register events
b1.addActionListener(this);


setTitle("simpleCal");
setSize(300,200);
setVisible(true);
}
public void actionPerformed(ActionEvent e)
{
int num1=Integer.parseInt(t1.getText());



String command = e.getActionCommand();

if(command.equals("gtable"))
{
String s="table \n \n";
for(int i=1;i<=10;i++)
{
s+="4 *"+i+"="+(num1*i)+"\n";
}
t3.setText(s);
}
}


public static void main(String args[])
{
new SimpleTab();
}
}