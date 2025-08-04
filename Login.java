
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Login extends JFrame implements ActionListener {

    JButton rules, back;
    JTextField tfname;
    JLabel image, quizTime;
    Timer slideInTimer;
    int xPosition = -210; // Starting position off the screen
    int yPosition = 200;

    Login() {
        getContentPane().setBackground(Color.BLACK);
        setLayout(null);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("image copy.png"));
        JLabel image = new JLabel(i1);
        image.setBounds(0, 0, 730, 500);
        add(image);

        quizTime = new JLabel("Quiz Time");
        quizTime.setFont(new Font("Tahoma", Font.BOLD, 50));
        quizTime.setForeground(new Color(255, 0, 255)); // Bright blue color
        quizTime.setBounds(xPosition, 200, 400, 60); // Initial position
        image.add(quizTime);

        JLabel heading = new JLabel("Mind Game");
        heading.setBounds(750, 60, 300, 45);
        heading.setFont(new Font("Tahoma", Font.BOLD, 40));
        heading.setForeground(new Color(30, 144, 254));
        add(heading);

        JLabel name = new JLabel("Enter your name");
        name.setBounds(810, 150, 300, 20);
        name.setFont(new Font("Mongolian Baiti", Font.BOLD, 18));
        name.setForeground(new Color(30, 144, 254));
        add(name);

        tfname = new JTextField();
        tfname.setBounds(735, 200, 300, 25);
        tfname.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(tfname);

        rules = new JButton("Rules");
        rules.setBounds(735, 270, 120, 25);
        rules.setBackground(new Color(30, 144, 254));
        rules.setForeground(Color.WHITE);
        rules.addActionListener(this);
        add(rules);

        back = new JButton("Back");
        back.setBounds(915, 270, 120, 25);
        back.setBackground(new Color(30, 144, 254));
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        add(back);

        setSize(1200, 500);
        setLocation(200, 150);
        setVisible(true);

        // Initialize and start the slide-in animation
        slideInTimer = new Timer(20, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                xPosition += 10; // Move the text 5 pixels per tick
                yPosition += 1;
                quizTime.setBounds(xPosition, 210, 500, 70);
                if (xPosition >= 190) { // Stop when it reaches the target position

                    slideInTimer.stop();
                }
            }
        });
        slideInTimer.start();
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == rules) {
            String name = tfname.getText();
            setVisible(false);
            new rules(name);
        } else if (ae.getSource() == back) {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new Login();
    }
}
