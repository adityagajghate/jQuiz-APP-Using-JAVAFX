import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class rules extends JFrame implements ActionListener {
    String name;
    JButton start, back;

    rules(String name) {
        this.name = name;

        getContentPane().setBackground(Color.BLACK);

        setLayout(null);

        JLabel heading = new JLabel(" WELCOME " + name + " to Mind Exercise ");
        heading.setBounds(50, 20, 700, 30);
        heading.setFont(new Font("Viner Hand ITC", Font.BOLD, 28));
        heading.setForeground(new Color(30, 144, 254));
        add(heading);

        JLabel rules = new JLabel();
        rules.setBounds(20, 90, 700, 350);
        rules.setFont(new Font("Tahoma", Font.PLAIN, 16));
        rules.setForeground(Color.PINK);

        rules.setText(
                "<html>" +
                        "1.  No data will be collected on the website regarding your responses or how many times you take the quiz."
                        + "<br><br>" +
                        "2.  Each question in the quiz is of multiple-choice or . Read each question carefully and click on the button next to your response."
                        + "<br><br>" +
                        "3.  After responding to a question, click on the  button at the bottom to go to the next."
                        + "<br><br>" +
                        "4.  The total score for the quiz is based on your responses to all questions." + "<br><br>" +
                        "<html>"

        );

        add(rules);

        back = new JButton("Back");
        back.setBounds(150, 500, 100, 30);
        back.setBackground(new Color(30, 144, 254));
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        add(back);

        start = new JButton("start");
        start.setBounds(400, 500, 100, 30);
        start.setBackground(new Color(30, 144, 254));
        start.setForeground(Color.WHITE);
        start.addActionListener(this);
        add(start);

        setSize(800, 650);
        setLocation(350, 100);
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == start) {

        } else {
            setVisible(false);
            new Login();
        }

    }

    public static void main(String[] args) {
        new rules("user");
    }
}
