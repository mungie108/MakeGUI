import javax.swing.*;
import java.awt.*;

public class MakeAGuiAssignment {
    public static void main(String[] args) {

        // Create JFrame
        JFrame frame = new JFrame("Fahrenheit/Celsius Converter");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(520, 400);

        // Create JPanel with boxlayout. Flowlayout blew chunks.
        JPanel main = new JPanel();
        main.setLayout(new BoxLayout(main, BoxLayout.Y_AXIS));

        // Create Row in the JPanel that will hold two columns
        JPanel row = new JPanel();
        row.setLayout(new BoxLayout(row, BoxLayout.X_AXIS));

        // Left column: F to C
        JPanel col1 = new JPanel();
        col1.setLayout(new BoxLayout(col1, BoxLayout.Y_AXIS));
        JTextField fahrenheitField = new JTextField();
        fahrenheitField.setPreferredSize(new Dimension(200, 36));
        fahrenheitField.setMaximumSize(fahrenheitField.getPreferredSize());

        //JLabel
        JLabel fLabel = new JLabel("Convert to Celsius", SwingConstants.CENTER);
        fLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        col1.add(fahrenheitField);
        col1.add(Box.createRigidArea(new Dimension(0, 6)));
        col1.add(fLabel);

        // Right column C to F
        JPanel col2 = new JPanel();
        col2.setLayout(new BoxLayout(col2, BoxLayout.Y_AXIS));
        JTextField celsiusField = new JTextField();
        celsiusField.setPreferredSize(new Dimension(200, 36));
        celsiusField.setMaximumSize(celsiusField.getPreferredSize());
        JLabel cLabel = new JLabel("Convert to Fahrenheit", SwingConstants.CENTER);
        cLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        col2.add(celsiusField);
        col2.add(Box.createRigidArea(new Dimension(0, 6)));
        col2.add(cLabel);

        // Use createRigidArea for the two columns side by side
        row.add(col1);
        row.add(Box.createRigidArea(new Dimension(20, 0)));
        row.add(col2);

        // Submission button
        JButton submitButton = getButton(fahrenheitField, celsiusField, frame);

        // Image centered below boxes
        ImageIcon icon = new ImageIcon("src/leaves2.jpg");
        JLabel imageLabel = new JLabel(icon);
        imageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Add padding for spacing visual appeal
        main.add(Box.createRigidArea(new Dimension(0, 10)));
        main.add(row);
        main.add(Box.createRigidArea(new Dimension(0, 15)));
        main.add(submitButton);
        main.add(Box.createRigidArea(new Dimension(0, 20)));
        main.add(imageLabel);

        frame.setContentPane(main);
        frame.setVisible(true);
    }

    //getButton private static - updated by IDE recommendation
    private static JButton getButton(JTextField fahrenheitField, JTextField celsiusField, JFrame frame) {
        JButton submitButton = new JButton("Press to Convert");
        submitButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        submitButton.setPreferredSize(new Dimension(120, 35));

        // Conversion Math
        // Sourced from gpt
        submitButton.addActionListener(e -> {
            try {
                if (!fahrenheitField.getText().isEmpty()) {
                    double f = Double.parseDouble(fahrenheitField.getText());
                    double c = (f - 32) * 5 / 9;
                    celsiusField.setText(String.format("%.2f", c));
                } else if (!celsiusField.getText().isEmpty()) {
                    double c = Double.parseDouble(celsiusField.getText());
                    double f = (c * 9 / 5) + 32;
                    fahrenheitField.setText(String.format("%.2f", f));
                } else {
                    JOptionPane.showMessageDialog(frame, "Enter a value to convert.", "Input Needed", JOptionPane.WARNING_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Please enter a valid number.", "Invalid Input", JOptionPane.ERROR_MESSAGE);
            }
        });
        return submitButton;
    }
}
