import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SimpleCalculator extends JFrame implements ActionListener {
    // UI Elements
    private JTextField displayField;
    private JPanel buttonPanel;
    
    // Calculator state variables
    private double firstNumber = 0;
    private String operator = "";
    private boolean isOperatorClicked = false;

    // Button labels arranged in a neat grid order
    private final String[] buttonLabels = {
        "7", "8", "9", "/",
        "4", "5", "6", "*",
        "1", "2", "3", "-",
        "C", "0", "=", "+",
        "%"
    };

    public SimpleCalculator() {
        // 1. Setup the main application window
        setTitle("Simple Calculator");
        setSize(350, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Centers the window
        setLayout(new BorderLayout(10, 10));

        // 2. Create and customize the display text field
        displayField = new JTextField("0");
        displayField.setEditable(false); // Prevents users from typing text
        displayField.setHorizontalAlignment(JTextField.RIGHT);
        displayField.setFont(new Font("Arial", Font.BOLD, 28));
        displayField.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(displayField, BorderLayout.NORTH);

        // 3. Create the button panel with a Grid Layout (5 rows, 4 columns)
        buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(5, 4, 5, 5));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // 4. Generate buttons, style them, and add them to the grid
        for (String label : buttonLabels) {
            JButton button = new JButton(label);
            button.setFont(new Font("Arial", Font.BOLD, 20));
            button.addActionListener(this); // Listen for button clicks
            buttonPanel.add(button);
        }

        add(buttonPanel, BorderLayout.CENTER);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();

        // Case A: User clicks the Clear button
        if (command.equals("C")) {
            displayField.setText("0");
            firstNumber = 0;
            operator = "";
            isOperatorClicked = false;
        }
        // Case B: User clicks the Equals button (Calculate result)
        else if (command.equals("=")) {
            try {
                double secondNumber = Double.parseDouble(displayField.getText());
                double result = calculate(firstNumber, secondNumber, operator);
                
                // Format display: show whole numbers without .0 decimal point
                if (result % 1 == 0) {
                    displayField.setText(String.valueOf((long) result));
                } else {
                    displayField.setText(String.valueOf(result));
                }
            } catch (ArithmeticException ex) {
                displayField.setText(ex.getMessage()); // Displays "Error: Div by 0"
            } catch (Exception ex) {
                displayField.setText("Error");
            }
            operator = ""; // Reset operation
        }
        // Case C: User clicks a math operator (+, -, *, /, %)
        else if (command.equals("+") || command.equals("-") || command.equals("*") || command.equals("/") || command.equals("%")) {
            firstNumber = Double.parseDouble(displayField.getText());
            operator = command;
            isOperatorClicked = true;
        }
        // Case D: User clicks a number digit (0-9)
        else {
            if (displayField.getText().equals("0") || isOperatorClicked) {
                displayField.setText(command); // Overwrite initial 0 or previous number
                isOperatorClicked = false;
            } else {
                displayField.setText(displayField.getText() + command); // Append digits
            }
        }
    }

    // Helper method to execute math and handle division by zero
    private double calculate(double num1, double num2, String op) {
        switch (op) {
            case "+": return num1 + num2;
            case "-": return num1 - num2;
            case "*": return num1 * num2;
            case "/":
                if (num2 == 0) {
                    throw new ArithmeticException("Error: Div by 0");
                }
                return num1 / num2;
            case "%":
                if (num2 == 0) {
                    throw new ArithmeticException("Error: Div by 0");
                }
                return num1 % num2;
            default: return num2; // If no operator is set, return current number
        }
    }

    // Main method to run the program
    public static void main(String[] args) {
        // Run the GUI creation on the Event Dispatch Thread for thread safety
        SwingUtilities.invokeLater(() -> {
            new SimpleCalculator().setVisible(true);
        });
    }
}
