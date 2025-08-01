import java.awt.*;
import java.awt.event.*;

public class sample extends Frame implements ActionListener, KeyListener {
    TextField tf;

    sample() {
        setTitle("Calculator");
        setSize(260, 330);
        setLayout(null);

        tf = new TextField();
        tf.setBounds(30, 50, 180, 30);
        tf.setEditable(true);
        tf.addKeyListener(this);
        add(tf);

        String[] buttons = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", "C", "=", "+"
        };

        int x = 30, y = 100;
        for (int i = 0; i < buttons.length; i++) {
            Button b = new Button(buttons[i]);
            b.setBounds(x, y, 40, 40);
            b.addActionListener(this);
            add(b);
            x += 50;
            if ((i + 1) % 4 == 0) {
                x = 30;
                y += 50;
            }
        }

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        handleInput(e.getActionCommand());
    }

    public void keyTyped(KeyEvent e) {
        char ch = e.getKeyChar();
        if ("0123456789.+-*/".indexOf(ch) >= 0) return;
        if (ch == '=' || ch == '\n') handleInput("=");
        else if (ch == 'c' || ch == 'C') handleInput("C");
        e.consume();
    }

    public void keyPressed(KeyEvent e) {}
    public void keyReleased(KeyEvent e) {}

    void handleInput(String input) {
        if (input.equals("C")) {
            tf.setText("");
        } else if (input.equals("=")) {
            try {
                tf.setText(String.valueOf(evaluate(tf.getText())));
            } catch (Exception ex) {
                tf.setText("Error");
            }
        } else {
            tf.setText(tf.getText() + input);
        }
    }

    double evaluate(String expr) throws Exception {
        expr = expr.replaceAll(" ", "");
        for (char op : new char[]{'+', '-', '*', '/'}) {
            int index = expr.indexOf(op);
            if (index > 0) {
                double a = Double.parseDouble(expr.substring(0, index));
                double b = Double.parseDouble(expr.substring(index + 1));
                return switch (op) {
                    case '+' -> a + b;
                    case '-' -> a - b;
                    case '*' -> a * b;
                    case '/' -> {
                        if (b == 0) throw new ArithmeticException("Divide by zero");
                        yield a / b;
                    }
                    default -> 0;
                };
            }
        }
        return Double.parseDouble(expr); // Just a number with no operator
    }

    public static void main(String[] args) {
        new sample();
    }
}
