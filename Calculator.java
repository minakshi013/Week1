import java.awt.*;
import java.awt.event.*;

public class Calculator extends Frame implements ActionListener {

    TextField display;
    double num1 = 0, num2 = 0, currentNumber = 0;
    String operator = "";

    public Calculator() {
        setTitle("Styled AWT Calculator");
        setSize(320, 420);
        setLayout(new GridLayout(5, 4, 5, 5));
        setBackground(new Color(245, 245, 245));

        Font btnFont = new Font("Arial", Font.BOLD, 16);

        display = new TextField();
        display.setEditable(false);
        display.setFont(new Font("Arial", Font.BOLD, 20));
        display.setBackground(Color.WHITE);
        display.setForeground(Color.BLACK);
        add(display);

        String[] buttons = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", "C", "=", "+"
        };

        for (String text : buttons) {
            Button button = new Button(text);
            button.setFont(btnFont);

            if (text.equals("C")) {
                button.setBackground(Color.RED);
                button.setForeground(Color.WHITE);
            } else if (text.equals("=")) {
                button.setBackground(new Color(0, 153, 76));
                button.setForeground(Color.WHITE);
            } else if (text.matches("[+\\-*/]")) {
                button.setBackground(new Color(255, 153, 0));
                button.setForeground(Color.WHITE);
            } else {
                button.setBackground(Color.LIGHT_GRAY);
            }

            button.addActionListener(this);
            add(button);
        }

        setVisible(true);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });
    }

    public void actionPerformed(ActionEvent ae) {
        String cmd = ae.getActionCommand();

        if (cmd.matches("[0-9]")) {
            currentNumber = currentNumber * 10 + Integer.parseInt(cmd);
            display.setText(display.getText() + cmd);
        }
        else if (cmd.equals("C")) {
            display.setText("");
            num1 = num2 = currentNumber = 0;
            operator = "";
        }
        else if (cmd.matches("[+\\-*/]")) {
            num1 = currentNumber;
            operator = cmd;
            display.setText("");
            currentNumber = 0;
        }
        else if (cmd.equals("=")) {
            num2 = currentNumber;
            try {
                double result = 0;

                switch (operator) {
                    case "+": result = num1 + num2; break;
                    case "-": result = num1 - num2; break;
                    case "*": result = num1 * num2; break;
                    case "/":
                        if (num2 == 0)
                            throw new ArithmeticException("Divide by Zero Error");
                        result = num1 / num2;
                }

                // 🔹 Point (.0) remove logic
                if (result == (int) result) {
                    display.setText(String.valueOf((int) result));
                } else {
                    display.setText(String.valueOf(result));
                }

                currentNumber = result;

            } catch (ArithmeticException e) {
                display.setText(e.getMessage());
                currentNumber = 0;
            }
            operator = "";
        }
    }

    public static void main(String[] args) {
        new Calculator();
    }
}