/*import java.applet.Applet;
import java.awt.*;
import java.awt.event.*;
import java.math.BigInteger;

public class FactorialApplet extends Applet implements ActionListener {

    TextField input, output;
    Button compute;

    public void init() {
        add(new Label("Enter Number:"));
        input = new TextField(10);
        add(input);

        compute = new Button("Compute");
        add(compute);
        compute.addActionListener(this);

        add(new Label("Factorial:"));
        output = new TextField(20);
        output.setEditable(false);
        add(output);
    }

    public void actionPerformed(ActionEvent e) {
        try {
            int n = Integer.parseInt(input.getText().trim());

            if (n < 0 || n > 1000) {
                output.setText("Enter 0 to 1000");
                return;
            }

            BigInteger fact = BigInteger.ONE;

            for (int i = 1; i <= n; i++) {
                fact = fact.multiply(BigInteger.valueOf(i));
            }

            output.setText(fact.toString());

        } catch (NumberFormatException ex) {
            output.setText("Enter a valid integer");
        }
    }
}*/

import java.awt.*;
import java.awt.event.*;
import java.math.BigInteger;
import javax.swing.*;

public class FactorialApplet extends JFrame implements ActionListener {

    JTextField input, output;
    JButton compute;

    public FactorialApplet() {
        setTitle("Factorial Calculator");
        setLayout(new FlowLayout());

        add(new JLabel("Enter Number:"));
        input = new JTextField(10);
        add(input);

        compute = new JButton("Compute");
        add(compute);
        compute.addActionListener(this);

        add(new JLabel("Factorial:"));
        output = new JTextField(20);
        output.setEditable(false);
        add(output);

        setSize(350, 160);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            int n = Integer.parseInt(input.getText().trim());

            if (n < 0 || n > 1000) {
                output.setText("Enter 0 to 1000");
                return;
            }

            BigInteger fact = BigInteger.ONE;

            for (int i = 1; i <= n; i++) {
                fact = fact.multiply(BigInteger.valueOf(i));
            }

            output.setText(fact.toString());

        } catch (NumberFormatException ex) {
            output.setText("Enter a valid integer");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
            new FactorialApplet().setVisible(true)
        );
    }
}
