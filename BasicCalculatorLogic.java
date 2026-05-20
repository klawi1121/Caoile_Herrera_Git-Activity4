import javax.swing.*; 
import java.awt.*; 
import java.awt.event.*; 

public class BasicCalculatorLogic {

    static double num1 = 0;
    static double num2 = 0;
    static String operator = "";
    static boolean waitingForNum2 = false;
    static boolean resultShown = false;

    public static void main(String[] args) {

        JFrame win = new JFrame("Calculator Logic");
        win.setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE);
        win.setSize(400, 600);

        win.setLayout(null);

        win.setLocationRelativeTo(null);

        JTextField screen = new JTextField();

        screen.setBounds(20, 20, 350, 60);
        screen.setFont(new Font(
                "Arial",
                Font.PLAIN,
                28));

        screen.setHorizontalAlignment(
                JTextField.RIGHT);

        screen.setEditable(false);

        win.add(screen);

        String[] keys = {
                "C", "←", "/", "*",
                "7", "8", "9", "-",
                "4", "5", "6", "+",
                "1", "2", "3", "=",
                "0", ".", "", ""
        };

        int index = 0;

        for (int row = 0; row < 5; row++) {

            for (int col = 0; col < 4; col++) {

                String key = keys[index++];

                if (!key.isEmpty()) {

                    JButton btn =
                            new JButton(key);

                    btn.setBounds(
                            20 + col * 88,
                            100 + row * 88,
                            80,
                            80
                    );

                    // Button action
                    btn.addActionListener(
                            new ActionListener() {

                        public void actionPerformed(
                                ActionEvent e) {

                            // Get current text
                            String txt =
                                    screen.getText();

                            switch (key) {

                                // Clear button
                                case "C":

                                    num1 = 0;
                                    num2 = 0;
                                    operator = "";

                                    waitingForNum2 =
                                            false;

                                    resultShown =
                                            false;

                                    screen.setText("");
                                    break;

                                // Backspace
                                case "←":

                                    if (!txt.isEmpty()) {

                                        screen.setText(
                                                txt.substring(
                                                        0,
                                                        txt.length()-1
                                                )
                                        );
                                    }
                                    break;

                                // Operators
                                case "+":
                                case "-":
                                case "*":
                                case "/":

                                    if (!txt.isEmpty()
                                            && !waitingForNum2) {

                                        num1 =
                                                Double.parseDouble(txt);

                                        operator = key;

                                        waitingForNum2 =
                                                true;

                                        resultShown =
                                                false;
                                    }

                                    break;

                                // Equal button
                                case "=":

                                    if (!operator.isEmpty()
                                            && !txt.isEmpty()) {

                                        num2 =
                                                Double.parseDouble(txt);

                                        try {

                                            double ans =
                                                    calculate();

                                            screen.setText(
                                                    formatResult(ans)
                                            );

                                            num1 = ans;

                                            operator = "";

                                            waitingForNum2 =
                                                    false;

                                            resultShown =
                                                    true;

                                        } catch (
                                                ArithmeticException ex) {

                                            screen.setText(
                                                    "Error"
                                            );
                                        }
                                    }

                                    break;

                                default:

                                    if (key.equals(".")
                                            && txt.contains(".")) {

                                        return;
                                    }

                                    if (waitingForNum2
                                            || resultShown) {

                                        screen.setText(key);

                                        waitingForNum2 =
                                                false;

                                        resultShown =
                                                false;

                                    } else {

                                        screen.setText(
                                                txt + key
                                        );
                                    }

                                    break;
                            }
                        }
                    });

                    // Add button
                    win.add(btn);
                }
            }
        }

        // Show window
        win.setVisible(true);
    }

    // Calculator method
    public static double calculate() {

        switch (operator) {

            case "+":
                return num1 + num2;

            case "-":
                return num1 - num2;

            case "*":
                return num1 * num2;

            case "/":

                if (num2 == 0) {

                    throw new ArithmeticException(
                            "Cannot divide by zero"
                    );
                }

                return num1 / num2;
        }

        return 0;
    }

    public static String formatResult(
            double value) {

        if (value == (long) value) {

            return String.format(
                    "%d",
                    (long) value
            );
        }

        // Decimal number
        return String.valueOf(value);
    }
}