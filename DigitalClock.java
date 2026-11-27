import javax.swing.*;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.awt.*;
class DigitalClock extends JFrame
{
    JLabel l1,l2;
    SimpleDateFormat s1,s2;
    DigitalClock(String s1)
    {
        super(s1);
    }
    DigitalClock()
    {

    }
    void setComponents()
    {
        l1 = new JLabel();
        l2 = new JLabel();
        Font f1 = new Font("Verdana",Font.BOLD,40);
        l1.setFont(f1);
        Color c1 = Color.RED;
        Color c2 = c1.brighter();             //brightning the Red Color
        l1.setForeground(c2);
        l1.setBackground(Color.BLACK);
        l1.setOpaque(true);           // showing the highlight layer

        l2.setFont(new Font("Vardana",Font.BOLD,40));
        l2.setForeground(c2);
        l2.setBackground(Color.BLACK);
        l2.setOpaque(true);

        
        setLayout(null);
        add(l1);
        add(l2);
        l1.setBounds(50,50,300,100);
        l2.setBounds(50,300,300,100);

        s1 = new SimpleDateFormat("hh:mm:ss a");    // date formate passing where a = am /pm formate
        s2 = new SimpleDateFormat("EEEEEEEEEEE");

        String time=s1.format(Calendar.getInstance().getTime());        //formate is a method of SDF which retrieve the current time 
        l1.setText(time);                     //setting time at label l1
        
        String day=s2.format(Calendar.getInstance().getTime());        //formate is a method of SDF which retrieve the current time 
        l2.setText(day);

        //reapeatedly changing the clock time
            while(true)
            {
                time=s1.format(Calendar.getInstance().getTime());
                l1.setText(time);

                day=s2.format(Calendar.getInstance().getTime());        //formate is a method of SDF which retrieve the current time 
                l2.setText(day);

                //for stopping the watch for 1 second we use the sleep state of thread class
                try
                {
                    Thread.sleep(1000);      //1000 (milisecond) = 1 second
                }
                catch(Exception e1)
                {

                }
            }
        }
    public static void main(String[] args)
    {
        DigitalClock dl = new DigitalClock("Digital Clock");
        dl.setVisible(true);
        dl.setSize(800,800);
        dl.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        dl.setComponents();
    
    }
}