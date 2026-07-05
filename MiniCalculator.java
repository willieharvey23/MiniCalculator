import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class MiniCalculator extends JFrame {

    private JTextField firstNumberField;
    private JTextField secondNumberField;
    private JTextField resultField;

    private JButton addButton;
    private JButton subtractButton;
    private JButton multiplyButton;
    private JButton divideButton;
    private JButton remainderButton;

    private final Font controlFont = new Font("Arial", Font.PLAIN, 14);

    public MiniCalculator() {
        setTitle("Mini Calculator");
        setSize(330, 330);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        createComponents();

        setVisible(true);
    }

    private void createComponents() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(220, 224, 230));

        GridBagConstraints layout = new GridBagConstraints();
        layout.insets = new Insets(8, 8, 8, 8);
        layout.fill = GridBagConstraints.HORIZONTAL;

        JLabel titleLabel = new JLabel("Mini Calculator", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.PLAIN, 24));
        titleLabel.setForeground(Color.BLACK);

        layout.gridx = 0;
        layout.gridy = 0;
        layout.gridwidth = 3;
        panel.add(titleLabel, layout);

        JLabel firstNumberLabel = new JLabel("Enter First Number:");
        setupLabel(firstNumberLabel);

        firstNumberField = new JTextField(10);
        setupTextField(firstNumberField);
        firstNumberField.setEditable(true);
        firstNumberField.setText("");

        layout.gridwidth = 1;
        layout.gridx = 0;
        layout.gridy = 1;
        panel.add(firstNumberLabel, layout);

        layout.gridx = 1;
        layout.gridy = 1;
        layout.gridwidth = 2;
        panel.add(firstNumberField, layout);

        JLabel secondNumberLabel = new JLabel("Enter Second Number:");
        setupLabel(secondNumberLabel);

        secondNumberField = new JTextField(10);
        setupTextField(secondNumberField);
        secondNumberField.setEditable(true);
        secondNumberField.setText("");

        layout.gridwidth = 1;
        layout.gridx = 0;
        layout.gridy = 2;
        panel.add(secondNumberLabel, layout);

        layout.gridx = 1;
        layout.gridy = 2;
        layout.gridwidth = 2;
        panel.add(secondNumberField, layout);

        addButton = new JButton("+");
        subtractButton = new JButton("-");
        multiplyButton = new JButton("x");
        divideButton = new JButton("/");
        remainderButton = new JButton("Rem");

        setupButton(addButton);
        setupButton(subtractButton);
        setupButton(multiplyButton);
        setupButton(divideButton);
        setupButton(remainderButton);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(220, 224, 230));
        buttonPanel.add(addButton);
        buttonPanel.add(subtractButton);
        buttonPanel.add(multiplyButton);
        buttonPanel.add(divideButton);
        buttonPanel.add(remainderButton);

        layout.gridx = 0;
        layout.gridy = 3;
        layout.gridwidth = 3;
        panel.add(buttonPanel, layout);

        JLabel resultLabel = new JLabel("Result:");
        setupLabel(resultLabel);

        resultField = new JTextField(10);
        setupTextField(resultField);
        resultField.setEditable(false);
        resultField.setForeground(Color.BLUE);

        layout.gridwidth = 1;
        layout.gridx = 0;
        layout.gridy = 4;
        panel.add(resultLabel, layout);

        layout.gridx = 1;
        layout.gridy = 4;
        layout.gridwidth = 2;
        panel.add(resultField, layout);

        addButton.addActionListener(event -> performOperation("+"));
        subtractButton.addActionListener(event -> performOperation("-"));
        multiplyButton.addActionListener(event -> performOperation("x"));
        divideButton.addActionListener(event -> performOperation("/"));
        remainderButton.addActionListener(event -> performOperation("Rem"));

        add(panel);
    }

    private void setupLabel(JLabel label) {
        label.setFont(controlFont);
        label.setForeground(Color.BLACK);
        label.setEnabled(true);
    }

    private void setupTextField(JTextField textField) {
        textField.setFont(controlFont);
        textField.setForeground(Color.BLACK);
        textField.setEnabled(true);
    }

    private void setupButton(JButton button) {
        button.setFont(controlFont);
        button.setForeground(Color.BLACK);
        button.setEnabled(true);
    }

    private void performOperation(String operation) {
        String firstText = firstNumberField.getText().trim();
        String secondText = secondNumberField.getText().trim();

        if (firstText.equals("")) {
            showError("The first number cannot be blank");
            return;
        }

        if (secondText.equals("")) {
            showError("The second number cannot be blank");
            return;
        }

        double firstNumber;
        double secondNumber;

        try {
            firstNumber = Double.parseDouble(firstText);
        } catch (NumberFormatException error) {
            showError("The first number must have only digits");
            return;
        }

        try {
            secondNumber = Double.parseDouble(secondText);
        } catch (NumberFormatException error) {
            showError("The second number must have only digits");
            return;
        }

        if (operation.equals("/") && secondNumber == 0) {
            showError("Cannot divide by zero, change the second number");
            return;
        }

        double result = 0;

        if (operation.equals("+")) {
            result = firstNumber + secondNumber;
        } else if (operation.equals("-")) {
            result = firstNumber - secondNumber;
        } else if (operation.equals("x")) {
            result = firstNumber * secondNumber;
        } else if (operation.equals("/")) {
            result = firstNumber / secondNumber;
        } else if (operation.equals("Rem")) {
            result = firstNumber % secondNumber;
        }

        resultField.setText(String.valueOf(result));
    }

    private void showError(String message) {
        resultField.setText("");
        JOptionPane.showMessageDialog(this, message);
    }

    public static void main(String[] args) {
        new MiniCalculator();
    }
}