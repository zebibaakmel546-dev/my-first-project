package login;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class login extends JFrame implements ActionListener {

JLabel title, nameLabel, result;
JTextField nameField;
JButton welcomeButton;

public login() {

    setTitle("User Login");
    setLayout(new FlowLayout());

    title = new JLabel("Welcome");
    nameLabel = new JLabel("Name:");

    nameField = new JTextField(15);

    welcomeButton = new JButton("Welcome");
    result = new JLabel("");

    add(title);
    add(nameLabel);
    add(nameField);
    add(welcomeButton);
    add(result);

    welcomeButton.addActionListener(this);

    setSize(300, 200);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setVisible(true);
}

public void actionPerformed(ActionEvent e) {

    String name = nameField.getText();
    result.setText("Welcome, " + name + "!");
}

public static void main(String[] args) {
    new Login();
}

}