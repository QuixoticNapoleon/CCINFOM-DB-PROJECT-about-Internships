import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JToggleButton;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

/**
 * Table view for managing internship application records.
 */
public class TableView extends JPanel {
    private static final int WIDTH = 1001;
    private static final int HEIGHT = 657;

    private static final Color BACKGROUND_COLOR = new Color(0, 153, 153);
    private static final Color TEXT_COLOR = Color.BLACK;

    private JLabel titleLabel;
    private JPanel titlePanel;
    private JPanel recordPanel;
    private JToggleButton studentButton;
    private JToggleButton academicButton;
    private JToggleButton fieldOfWorkButton;
    private JToggleButton internshipProgramButton;
    private JToggleButton internshipBranchButton;
    private JButton reportsButton;
    private JPanel functionPanel;
    private JButton addButton;
    private JButton deleteButton;
    private JButton updateButton;
    private JTable displayTable;
    private JScrollPane tableScrollPane;

    public TableView() {
        initializeComponents();
    }

    private void initializeComponents() {
        setBackground(BACKGROUND_COLOR);
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setLayout(new BorderLayout());

        titleLabel = new JLabel("Unpaid Internship App", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Verdana", Font.PLAIN, 36));
        titleLabel.setForeground(TEXT_COLOR);

        titlePanel = new JPanel(new BorderLayout());
        titlePanel.setOpaque(false);
        titlePanel.setPreferredSize(new Dimension(WIDTH, 54));
        titlePanel.add(titleLabel, BorderLayout.CENTER);

        studentButton = createRecordButton("Student Records");
        studentButton.addActionListener(this::studentButtonActionPerformed);
        academicButton = createRecordButton("Academic Degree");
        academicButton.addActionListener(this::academicButtonActionPerformed);
        fieldOfWorkButton = createRecordButton("Field of Work");
        fieldOfWorkButton.addActionListener(this::fieldOfWorkButtonActionPerformed);
        internshipProgramButton = createRecordButton("Internship Program");
        internshipProgramButton.addActionListener(this::internshipProgramButtonActionPerformed);
        internshipBranchButton = createRecordButton("Internship Branch");
        internshipBranchButton.addActionListener(this::internshipBranchButtonActionPerformed);
        reportsButton = createActionButton("Generate Reports");
        reportsButton.addActionListener(this::reportsButtonActionPerformed);

        recordPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 8));
        recordPanel.setOpaque(false);
        recordPanel.setPreferredSize(new Dimension(WIDTH, 64));
        recordPanel.add(studentButton);
        recordPanel.add(academicButton);
        recordPanel.add(fieldOfWorkButton);
        recordPanel.add(internshipProgramButton);
        recordPanel.add(internshipBranchButton);
        recordPanel.add(reportsButton);

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);
        headerPanel.add(titlePanel, BorderLayout.NORTH);
        headerPanel.add(recordPanel, BorderLayout.CENTER);
        add(headerPanel, BorderLayout.NORTH);

        addButton = createActionButton("Add");
        addButton.addActionListener(this::addButtonActionPerformed);
        deleteButton = createActionButton("Delete");
        deleteButton.addActionListener(this::deleteButtonActionPerformed);
        updateButton = createActionButton("Update");
        updateButton.addActionListener(this::updateButtonActionPerformed);

        functionPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 20));
        functionPanel.setOpaque(false);
        functionPanel.setPreferredSize(new Dimension(95, HEIGHT));
        functionPanel.add(addButton);
        functionPanel.add(deleteButton);
        functionPanel.add(updateButton);
        add(functionPanel, BorderLayout.WEST);

        DefaultTableModel tableModel = new DefaultTableModel(
            new Object[][] {},
            new String[] {"Title 1", "Title 2", "Title 3", "Title 4"}
        );
        displayTable = new JTable(tableModel);
        displayTable.setGridColor(TEXT_COLOR);
        displayTable.getTableHeader().setResizingAllowed(false);
        displayTable.getTableHeader().setReorderingAllowed(false);

        tableScrollPane = new JScrollPane(displayTable);
        tableScrollPane.setBorder(BorderFactory.createLineBorder(TEXT_COLOR));
        add(tableScrollPane, BorderLayout.CENTER);
    }

    private JToggleButton createRecordButton(String text) {
        JToggleButton button = new JToggleButton(text);
        button.setFont(new Font("Verdana", Font.PLAIN, 12));
        button.setPreferredSize(new Dimension(132, 33));
        button.setFocusPainted(false);
        return button;
    }

    private JButton createActionButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Verdana", Font.PLAIN, 12));
        button.setPreferredSize(new Dimension(92, 33));
        button.setFocusPainted(false);
        return button;
    }

    private void addButtonActionPerformed(java.awt.event.ActionEvent event) {
        // TODO: add the selected record.
    }

    private void deleteButtonActionPerformed(java.awt.event.ActionEvent event) {
        // TODO: delete the selected record.
    }

    private void updateButtonActionPerformed(java.awt.event.ActionEvent event) {
        // TODO: update the selected record.
    }

    private void reportsButtonActionPerformed(java.awt.event.ActionEvent event) {
        // TODO: generate a report.
    }

    private void studentButtonActionPerformed(java.awt.event.ActionEvent event) {
        // TODO: display student records.
    }

    private void academicButtonActionPerformed(java.awt.event.ActionEvent event) {
        // TODO: display academic degree records.
    }

    private void fieldOfWorkButtonActionPerformed(java.awt.event.ActionEvent event) {
        // TODO: display field-of-work records.
    }

    private void internshipProgramButtonActionPerformed(java.awt.event.ActionEvent event) {
        // TODO: display internship program records.
    }

    private void internshipBranchButtonActionPerformed(java.awt.event.ActionEvent event) {
        // TODO: display internship branch records.
    }
}
