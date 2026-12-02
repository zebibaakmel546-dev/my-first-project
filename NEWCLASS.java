
import javax.swing.*;  // Imports Swing classes for GUI components
import java.awt.*;     // Imports AWT classes for layout, font, and size

public class NEWCLASS {

    public static void main(String[] args) {

        // Creates the main window with the title "My Java AWT GUI"
        JFrame myframe = new JFrame("My Java AWT GUI");

        // Sets the window width to 600 and height to 400 pixels
        myframe.setSize(600, 400);

        // Closes the program when the user clicks the X button
        myframe.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Arranges components vertically from top to bottom
        myframe.setLayout(
            new BoxLayout(myframe.getContentPane(), BoxLayout.Y_AXIS)
        );

        // Creates a label that displays the text "Welcome"
        JLabel title = new JLabel("Welcome");

        // Sets the title font to Arial, bold, and size 40
        title.setFont(new Font("Arial", Font.BOLD, 40));

        // Creates a label that displays "Name:"
        JLabel nameLabel = new JLabel("Name:");

        // Creates a text field where the user can enter their name
        JTextField nameField = new JTextField(15);

        // Sets the maximum width to 200 and height to 30 pixels
        nameField.setMaximumSize(new Dimension(200, 30));

        // Creates a button with the text "Welcome"
        JButton mybtn = new JButton("Welcome");

        // Creates a button with the text "Exit"
        JButton exit = new JButton("Exit");

        // Executes this code when the Welcome button is clicked
        mybtn.addActionListener(e ->
            JOptionPane.showMessageDialog(
                myframe,
                "Welcome " + nameField.getText()
            )
        );

        // Exits the program when the Exit button is clicked
        exit.addActionListener(e -> System.exit(0));

        // Creates an array containing all GUI components
        for (JComponent c : new JComponent[]{
            title, nameLabel, nameField, mybtn, exit
        }) {

            // Aligns each component to the left side
           
            c.setAlignmentX(Component.LEFT_ALIGNMENT);

            // Adds the component to the main window
           
            myframe.add(c);
        }

        // Makes the window visible on the screen
        myframe.setVisible(true);
    }
}
