import java.awt.event.*;
import javax.swing.*;

public class Modified_ClickGame extends JFrame implements ActionListener {

    private final JLabel label;
    private final JButton button1, button2;
    private int score = 0;

    public Modified_ClickGame() {
        setTitle("Click Game");
        setSize(500, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        label = new JLabel("Score: 0");
        label.setBounds(210, 30, 100, 30);
        add(label);

        button1 = new JButton("Click Me!!");
        button1.setBounds(90, 80, 120, 40);
        button1.addActionListener(this);
        add(button1);

        button2 = new JButton("Reset");
        button2.setBounds(250, 80, 120, 40);
        button2.addActionListener(this);
        add(button2);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == button1) {
            score++;
            label.setText("Score: " + score);

            if (score == 50 || score==100) {
                JOptionPane.showMessageDialog(this, "Congratulations!! You got the score: " + score);
            }
        }

        if (e.getSource()==button2) {
            score = 0;
            label.setText("Score: "+score);
        }

    }

    public static void main(String[] args) {
        new Modified_ClickGame();
    }

}