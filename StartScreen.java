import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import java.awt.event.FocusEvent;
import java.awt.event.FocusAdapter;

/**
 * Start screen for the unpaid internship application.
 */
public class StartScreen extends JPanel {
    private static final String NAME_PLACEHOLDER = "Enter username";
    private static final int WIDTH = 1001;
    private static final int HEIGHT = 657;

    private JLabel titleLabel;
    private JTextField nameTextField;
    private JButton enterButton;

    public StartScreen() {
        initializeComponents();
    }

    private void initializeComponents() {
        setBackground(new Color(0, 153, 153));
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setLayout(new GridBagLayout());

        titleLabel = new JLabel("Unpaid Internship App", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Verdana", Font.PLAIN, 36));
        titleLabel.setForeground(Color.BLACK);

        nameTextField = new JTextField(NAME_PLACEHOLDER, 15);
        nameTextField.setFont(new Font("Verdana", Font.PLAIN, 12));
        nameTextField.setForeground(Color.GRAY);
        nameTextField.setPreferredSize(new Dimension(167, 33));
        nameTextField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent event) {
                clearNamePlaceholder();
            }

            @Override
            public void focusLost(FocusEvent event) {
                restoreNamePlaceholder();
            }
        });

        enterButton = new JButton("Enter");
        enterButton.setPreferredSize(new Dimension(92, 33));

        JPanel nameEntryPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 18, 0));
        nameEntryPanel.setOpaque(false);
        nameEntryPanel.add(nameTextField);
        nameEntryPanel.add(enterButton);

        GridBagConstraints constraints = new GridBagConstraints();
        constraints.gridx = 0;
        constraints.gridy = 0;
        constraints.fill = GridBagConstraints.HORIZONTAL;
        constraints.weightx = 1;
        constraints.insets = new Insets(34, 20, 0, 20);
        add(titleLabel, constraints);

        constraints.gridy = 1;
        constraints.fill = GridBagConstraints.NONE;
        constraints.weighty = 1;
        constraints.anchor = GridBagConstraints.CENTER;
        constraints.insets = new Insets(0, 20, 0, 20);
        add(nameEntryPanel, constraints);
    }

    private void clearNamePlaceholder() {
        if (NAME_PLACEHOLDER.equals(nameTextField.getText())) {
            nameTextField.setText("");
            nameTextField.setForeground(Color.BLACK);
        }
    }

    private void restoreNamePlaceholder() {
        if (nameTextField.getText().isEmpty()) {
            nameTextField.setText(NAME_PLACEHOLDER);
            nameTextField.setForeground(Color.GRAY);
        }
    }

    public String getEnteredName() {
        String enteredName = nameTextField.getText();
        if (NAME_PLACEHOLDER.equals(enteredName)) {
            return "";
        }
        return enteredName.trim();
    }
}
