
import java.awt.event.*;
import javax.swing.*;

public class my_first_calc extends JFrame implements ActionListener {
    private final JLabel label;
    private final JButton button1;
    private final JButton button2, button3, button4, button5, button6, button7, button8, button9, button10, button11,
            button12, button13, button14, button15, button16, button17, button18, button19, button20;
    private String currentInput = "";

    public my_first_calc() {
        setTitle("My First Calc");
        setSize(380, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        label = new JLabel("Result = 0");
        label.setBounds(160, 10, 90, 10);
        add(label);

        button1 = new JButton("AC"); // Button1
        button1.setBounds(50, 50, 50, 50);
        button1.addActionListener(this);
        add(button1);

        button2 = new JButton("⌫"); // Button2
        button2.setBounds(120, 50, 50, 50);
        button2.addActionListener(this);
        add(button2);

        button3 = new JButton("+/-"); // Button3
        button3.setBounds(190, 50, 50, 50);
        button3.addActionListener(this);
        add(button3);

        button4 = new JButton("÷"); // Button4
        button4.setBounds(260, 50, 50, 50);
        button4.addActionListener(this);
        add(button4);

        button5 = new JButton("7"); // Button5
        button5.setBounds(50, 120, 50, 50);
        button5.addActionListener(this);
        add(button5);

        button6 = new JButton("8"); // Button6
        button6.setBounds(120, 120, 50, 50);
        button6.addActionListener(this);
        add(button6);

        button7 = new JButton("9"); // Button7
        button7.setBounds(190, 120, 50, 50);
        button7.addActionListener(this);
        add(button7);

        button8 = new JButton("x"); // Button8
        button8.setBounds(260, 120, 50, 50);
        button8.addActionListener(this);
        add(button8);

        button9 = new JButton("4"); // Button9
        button9.setBounds(50, 190, 50, 50);
        button9.addActionListener(this);
        add(button9);

        button10 = new JButton("5"); // Button10
        button10.setBounds(120, 190, 50, 50);
        button10.addActionListener(this);
        add(button10);

        button11 = new JButton("6"); // Button11
        button11.setBounds(190, 190, 50, 50);
        button11.addActionListener(this);
        add(button11);

        button12 = new JButton("-"); // Button12
        button12.setBounds(260, 190, 50, 50);
        button12.addActionListener(this);
        add(button12);

        button13 = new JButton("1"); // Button13
        button13.setBounds(50, 260, 50, 50);
        button13.addActionListener(this);
        add(button13);

        button14 = new JButton("2"); // Button14
        button14.setBounds(120, 260, 50, 50);
        button14.addActionListener(this);
        add(button14);

        button15 = new JButton("3"); // Button15
        button15.setBounds(190, 260, 50, 50);
        button15.addActionListener(this);
        add(button15);

        button16 = new JButton("+"); // Button16
        button16.setBounds(260, 260, 50, 50);
        button16.addActionListener(this);
        add(button16);

        button17 = new JButton("%"); // Button17
        button17.setBounds(50, 330, 50, 50);
        button17.addActionListener(this);
        add(button17);

        button18 = new JButton("0"); // Button18
        button18.setBounds(120, 330, 50, 50);
        button18.addActionListener(this);
        add(button18);

        button19 = new JButton("."); // Button19
        button19.setBounds(190, 330, 50, 50);
        button19.addActionListener(this);
        add(button19);

        button20 = new JButton("="); // Button20
        button20.setBounds(260, 330, 50, 50);
        button20.addActionListener(this);
        add(button20);

        //Alternative Method
        /*JButton[] buttons = {button1, button2, button3, button4, button5, button6, button7, button8, button9, button10, 
                             button11, button12, button13, button14, button15, button16, button17, button18, button19, button20};
        for (JButton b : buttons) {
            b.addActionListener(this);
        }*/

        setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent e){
        JButton clickedButton=(JButton) e.getSource();
        String command = clickedButton.getText();
        
        if(command.equals("AC")){
            currentInput="";
            label.setText("");
        }
        else if (command.equals("⌫")){
            if(currentInput.length()>0){
                currentInput=currentInput.substring(0,currentInput.length()-1);
                label.setText(currentInput.isEmpty()?"0":currentInput);
            }
        }
        else if("0123456789.+-x÷".contains(command)){
            currentInput+=command;
            label.setText(currentInput);
        }
        else{
            label.setText("Operator: "+command);
        }
    }

    public static void main(String[] args) {
        new my_first_calc();
    }
}
