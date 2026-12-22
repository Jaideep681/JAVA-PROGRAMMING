/*
import java.applet.Applet;
import java.awt.Graphics;

public class MessageApplet extends Applet {

    public void paint(Graphics g) {
        g.drawString("Welcome to Java Programming!", 50, 50);
    }
}
*/
import java.awt.Graphics;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class MessageApplet extends JPanel {

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawString("Welcome to Java Programming!", 50, 50);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Message Program");
        frame.add(new MessageApplet());
        frame.setSize(400, 150);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
