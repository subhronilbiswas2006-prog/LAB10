import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RegistrationForm extends JFrame {

    public RegistrationForm() {

        setTitle("Registration Form");
        setSize(500, 500);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel l1 = new JLabel("Name:");
        l1.setBounds(50, 50, 100, 30);
        add(l1);

        JLabel l2 = new JLabel("Address:");
        l2.setBounds(50, 100, 100, 30);
        add(l2);

        JLabel l3 = new JLabel("Gender:");
        l3.setBounds(50, 200, 100, 30);
        add(l3);

        JLabel l4 = new JLabel("Hobbies:");
        l4.setBounds(50, 250, 100, 30);
        add(l4);

        JTextField t1 = new JTextField();
        t1.setBounds(150, 50, 200, 30);
        add(t1);

        JTextArea ta = new JTextArea();
        ta.setBounds(150, 100, 200, 60);
        add(ta);

        JRadioButton r1 = new JRadioButton("Male");
        r1.setBounds(150, 200, 80, 30);
        JRadioButton r2 = new JRadioButton("Female");
        r2.setBounds(230, 200, 80, 30);

        ButtonGroup bg = new ButtonGroup();
        bg.add(r1);
        bg.add(r2);

        add(r1);
        add(r2);

        JCheckBox c1 = new JCheckBox("Reading");
        c1.setBounds(150, 250, 100, 30);
        JCheckBox c2 = new JCheckBox("Sports");
        c2.setBounds(250, 250, 100, 30);

        add(c1);
        add(c2);

        JButton b1 = new JButton("Submit");
        b1.setBounds(180, 320, 100, 30);
        add(b1);

        ImageIcon icon = new ImageIcon("image.png"); // place image in same folder
        JLabel imgLabel = new JLabel(icon);
        imgLabel.setBounds(380, 20, 100, 100);
        add(imgLabel);

        setVisible(true);
    }

    public static void main(String[] args) {
        new RegistrationForm();
    }
}