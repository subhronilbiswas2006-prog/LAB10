import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RGBColour extends JFrame implements ActionListener {

    JComboBox<Integer> redBox, greenBox, blueBox;
    JButton button;
    JPanel panel;

    public RGBColour() {

        setTitle("My Frame");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        panel = new JPanel();
        panel.setLayout(null);

        Integer values[] = new Integer[256];
        for (int i = 0; i <= 255; i++)
            values[i] = i;

        redBox = new JComboBox<>(values);
        redBox.setBounds(80, 30, 60, 30);

        greenBox = new JComboBox<>(values);
        greenBox.setBounds(200, 30, 60, 30);

        blueBox = new JComboBox<>(values);
        blueBox.setBounds(320, 30, 60, 30);

        JLabel l1 = new JLabel("Red");
        l1.setBounds(50, 30, 40, 30);
        l1.setForeground(Color.RED);

        JLabel l2 = new JLabel("Green");
        l2.setBounds(150, 30, 50, 30);
        l2.setForeground(Color.GREEN);

        JLabel l3 = new JLabel("Blue");
        l3.setBounds(280, 30, 40, 30);
        l3.setForeground(Color.BLUE);

        button = new JButton("Show Output");
        button.setBounds(200, 80, 120, 30);

        button.addActionListener(this);

        panel.add(l1);
        panel.add(redBox);
        panel.add(l2);
        panel.add(greenBox);
        panel.add(l3);
        panel.add(blueBox);
        panel.add(button);

        add(panel);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        int r = (Integer) redBox.getSelectedItem();
        int g = (Integer) greenBox.getSelectedItem();
        int b = (Integer) blueBox.getSelectedItem();

        panel.setBackground(new Color(r, g, b));
    }

    public static void main(String[] args) {
        new RGBColour();
    }
}