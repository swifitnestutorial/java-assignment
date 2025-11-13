// Q1) WAP to create a frame with label,text,button componenets using inheritance.
import java.awt.Button;
import java.awt.Frame;
import java.awt.Label;
import java.awt.TextField;
class FrameDemo extends Frame
{
FrameDemo()
{
setSize(800,900);
Button btn=new Button("click me");
btn.setBounds(100,100,60,40);
Label lb1=new Label("enter first no");
lb1.setBounds(100,165,100,40);
TextField tf=new TextField();
tf.setBounds(240,165,100,40);
add(tf);
add(lb1);
add(btn);
setLayout(null);
setVisible(true);
setTitle("it's FrameDemo");
}
public static void main(String args[])
{
FrameDemo ad = new FrameDemo();
}
}
