import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ColourList extends JFrame implements ActionListener {

    JList<String> list;
    JButton button;
    JPanel panel;

    public ColourList() {

        setTitle("My Frame");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        panel = new JPanel();
        panel.setLayout(null);

        String colors[] = {"White", "Orange", "Red", "Blue"};
        list = new JList<>(colors);
        list.setBounds(50, 50, 100, 80);

        button = new JButton("Click");
        button.setBounds(200, 70, 80, 30);

        button.addActionListener(this);

        panel.add(list);
        panel.add(button);

        add(panel);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        String selected = list.getSelectedValue();

        if (selected.equals("White"))
            panel.setBackground(Color.WHITE);
        else if (selected.equals("Orange"))
            panel.setBackground(Color.ORANGE);
        else if (selected.equals("Red"))
            panel.setBackground(Color.RED);
        else if (selected.equals("Blue"))
            panel.setBackground(Color.BLUE);
    }

    public static void main(String[] args) {
        new ColourList();
    }
}