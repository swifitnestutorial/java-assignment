// Q14)	WAP to create following GUI by using getActionCommand .
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
 public class BoldIt extends JFrame implements ActionListener
{
JTextField t1;
Button b1,b2,b3,b4,b5;
int size=16;
Boolean bold=false , italic = false;

BoldIt()
{

t1=new JTextField("hello java",20);

//t1.seFont(new Font("Arial",Font.PLAIN,size));
add(t1);

b1=new Button("Bold");
b2=new Button("Italic");
b3=new Button("Font++");
b4=new Button("Font--");
b5=new Button("Bold/Italic");
setLayout(new FlowLayout());


add(b1);
add(b2);add(b3);add(b4);
add(b5);
add(t1);

//register events
b1.addActionListener(this);
b2.addActionListener(this);
b3.addActionListener(this);
b4.addActionListener(this);
b5.addActionListener(this);


setTitle("bold and italic");
setSize(300,200);
setVisible(true);

setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

}
public void actionPerformed(ActionEvent e)
{
String sc = e.getActionCommand();

if(sc.equals("Bold"))
bold=!bold;
else if(sc.equals("Italic"))
italic=!italic;
else if(sc.equals("Bold/Italic"))
{
bold=true;
italic=true;
}
else if(sc.equals("Font++"))
size+=2;
else if(sc.equals("Font--"))
size-=2;

int style=Font.PLAIN;
if(bold && italic)
style=Font.BOLD| Font.ITALIC;
else if(bold)
style=Font.BOLD;
else if(italic)
style=Font.ITALIC;

t1.setFont(new Font("Arial",style,size));
}
public static void main(String args[])
{
new BoldIt();
}
}