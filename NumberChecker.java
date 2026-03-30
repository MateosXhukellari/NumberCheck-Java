import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class NumberChecker extends JFrame {

    private JTextField numberField;
    private JLabel resultLabel;

    public NumberChecker() {
        setTitle("Positive or Negative Checker");
        setSize(350, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(4, 1, 10, 10));

        JLabel prompt = new JLabel("Enter a number:", SwingConstants.CENTER);
        numberField = new JTextField();
        numberField.setHorizontalAlignment(JTextField.CENTER);

        JButton checkButton = new JButton("Check");
        resultLabel = new JLabel("", SwingConstants.CENTER);
        resultLabel.setFont(new Font("Arial", Font.BOLD, 16));

        checkButton.addActionListener(e -> checkNumber());
        numberField.addActionListener(e -> checkNumber()); // also trigger on Enter key

        add(prompt);
        add(numberField);
        add(checkButton);
        add(resultLabel);

        setVisible(true);
    }

    private void checkNumber() {
        String input = numberField.getText().trim();
        try {
            double number = Double.parseDouble(input);
            if (number > 0) {
                resultLabel.setText(number + " is POSITIVE");
                resultLabel.setForeground(new Color(0, 150, 0));
            } else if (number < 0) {
                resultLabel.setText(number + " is NEGATIVE");
                resultLabel.setForeground(Color.RED);
            } else {
                resultLabel.setText(number + " is ZERO");
                resultLabel.setForeground(Color.BLUE);
            }
        } catch (NumberFormatException ex) {
            resultLabel.setText("Invalid input! Enter a valid number.");
            resultLabel.setForeground(Color.ORANGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(NumberChecker::new);
    }
}
