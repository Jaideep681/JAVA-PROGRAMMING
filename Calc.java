
/*import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class Practice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter sentence: ");
        String text = sc.nextLine().toLowerCase();
        String[] words = text.split("[^0-9a-z']+");
        Map<String, Integer> frequency = new LinkedHashMap<>();
        for (String word : words) {
            if (!word.isEmpty()) {
                frequency.put(word, frequency.getOrDefault(word, 0) + 1);
            }
        }
        System.out.println("Word Frequencies: ");
        for (Map.Entry<String, Integer> entry : frequency.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
        sc.close();
    }
}
*/
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Calc extends JFrame implements ActionListener {
    private JTextField display;
    private double num1, num2;
    private char operator;

    Calc() {
        setTitle("Simple Calculator");
        setSize(250, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        display = new JTextField();
        display.setEditable(false);
        add(display, BorderLayout.NORTH);
        JPanel panel = new JPanel(new GridLayout(4, 4, 5, 5));
        panel.setBackground(Color.LIGHT_GRAY);
        panel.setForeground(Color.RED);
        String[] buttons = {
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "0", "C", "=", "+",
        };
        for (String text : buttons) {
            JButton button = new JButton(text);
            button.addActionListener(this);
            panel.add(button);
        }
        add(panel, BorderLayout.CENTER);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        if (command.matches("[0-9]")) {
            display.setText(display.getText() + command);
        } else if (command.equals("C")) {
            display.setText("");
            num1 = 0;
            num2 = 0;
            operator = '\0';
        } else if (command.matches("[+\\-*/]")) {
            if (display.getText().isEmpty()) {
                return;
            }
            num1 = Double.parseDouble(display.getText());
            operator=command.charAt(0);
            display.setText("");
        } else if (command.equals("=")) {
            if (display.getText().isEmpty() || operator == '\0') {
                return;
            }
            num2 = Double.parseDouble(display.getText());
            double result = 0;
            switch (operator) {
                case '+':
                    result = num1 + num2;
                    break;
                case '-':
                    result = num1 - num2;
                    break;
                case '*':
                    result = num1 * num2;
                    break;
                case '/':
                    if (num2 == 0) {
                        display.setText("Error: Dividing by 0");
                        return;
                    }
                    result = num1 / num2;
                    break;
            }
            display.setText(String.valueOf(result));
            operator='\0';
        }
    }

    public static void main(String[] args) {
        new Calc();
    }
}