//import java.awt.*;
import javax.swing.*;

public class javaawt {
    public static void main(String[] args){
        //TODO code application logic here
        //instantiate object from the classes
        // title constructor
        JFrame myframe = new JFrame("My AWT GUI"); // title   tooltip
        myframe.setSize(400, 300);
        // [] -- array
        // () method, function, constructor
        // constructor -- special type of method

        JButton mybtn= new JButton("click me");
        mybtn.addActionListener(e -> JOptionPane.showMessageDialog(myframe, "Welcome to AWT"));
        // System.out.print("Hello");
        // layout app add()
        // framelayout
        myframe.add(mybtn);
        // methods to display the screen to the user
        // C£ dispose(), hide(), setVisible()
        myframe.setVisible(true);
        // system.exit();

        /*
        <body>  // container


         */


    }
}