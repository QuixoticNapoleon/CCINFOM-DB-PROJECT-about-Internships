import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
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
    private JButton filterButton;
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
        studentButton.addActionListener(event -> 
            studentButtonActionPerformed(JavaSQL.getStudentRecord(JavaSQL.itemsS, 0, "", 0, 0, "", "", 0)));

        academicButton = createRecordButton("Academic Degree");
        academicButton.addActionListener(event -> 
            academicButtonActionPerformed(JavaSQL.getAcademicDegreeProgramRecord(JavaSQL.itemsAD, 0, "", 0)));

        fieldOfWorkButton = createRecordButton("Field of Work");
        fieldOfWorkButton.addActionListener(event ->
            fieldOfWorkButtonActionPerformed(JavaSQL.getFieldOfWorkRecord(JavaSQL.itemsF, 0, "", "")));

        internshipProgramButton = createRecordButton("Internship Program");
        internshipProgramButton.addActionListener(event -> 
            internshipProgramButtonActionPerformed(JavaSQL.getInternshipProgramRecord(JavaSQL.itemsIP, 0, "", 0, 0, null, null, null, null, 0, "")));

        internshipBranchButton = createRecordButton("Internship Branch");
        internshipBranchButton.addActionListener(event -> 
            internshipBranchButtonActionPerformed(JavaSQL.getInternshipBranchRecord(JavaSQL.itemsIB, 0,"","")));

        reportsButton = createActionButton("Generate Reports");
        reportsButton.addActionListener(this::reportsButtonActionPerformed);

        ButtonGroup recordButtonGroup = new ButtonGroup();
        recordButtonGroup.add(studentButton);
        recordButtonGroup.add(academicButton);
        recordButtonGroup.add(fieldOfWorkButton);
        recordButtonGroup.add(internshipProgramButton);
        recordButtonGroup.add(internshipBranchButton);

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
        filterButton = createActionButton("Filter");
        filterButton.addActionListener(this::filterButtonActionPerformed);

        functionPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 20));
        functionPanel.setOpaque(false);
        functionPanel.setPreferredSize(new Dimension(95, HEIGHT));
        functionPanel.add(addButton);
        functionPanel.add(deleteButton);
        functionPanel.add(updateButton);
        functionPanel.add(filterButton);
        add(functionPanel, BorderLayout.WEST);

        DefaultTableModel tableModel = new DefaultTableModel(
            new Object[][] {},
            new String[] {"       ", "       ", "       ", "       "}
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

    private void addButtonActionPerformed(ActionEvent event) {
        // TODO: add the selected record.
    }

    private void deleteButtonActionPerformed(ActionEvent event) {
        // TODO: delete the selected record.
    }

    private void updateButtonActionPerformed(ActionEvent event) {
        // TODO: update the selected record.
    }

    private void filterButtonActionPerformed(ActionEvent event) {

    }

    private void reportsButtonActionPerformed(ActionEvent event) {
        // TODO: generate a report.
    }

    private void studentButtonActionPerformed(List<Student> students) {
        DefaultTableModel model = (DefaultTableModel) displayTable.getModel();

        //Clears the table rows
        model.setRowCount(0);

        //Sets the column headers
        model.setColumnIdentifiers(JavaSQL.itemsS);

        //Adds the data to the table
        for (Student student : students) {
            model.addRow(new Object[]{
                student.getStudentID(),
                student.getStudentName(),
                student.getDegreeProgramID(),
                student.getAge(),
                student.getLocation(),
                student.getUniversity(),
                student.getYearLevel()
            });
        }
    }

    private void academicButtonActionPerformed(List<AcademicDegreeProgram> ADPs) {
        DefaultTableModel model = (DefaultTableModel) displayTable.getModel();
        
        //Clears the table rows
        model.setRowCount(0);

        //Sets the column headers
        model.setColumnIdentifiers(JavaSQL.itemsS);

        //Adds the data to the table
        for (AcademicDegreeProgram ADP : ADPs) {
            model.addRow(new Object[]{
                ADP.getDegreeProgramID(),
                ADP.getDegreeProgramName(),
                ADP.getFieldID()
            });
        }
    }

    private void fieldOfWorkButtonActionPerformed(List<FieldOfWork> FWs) {
        DefaultTableModel model = (DefaultTableModel) displayTable.getModel();
        
        //Clears the table rows
        model.setRowCount(0);

        //Sets the column headers
        model.setColumnIdentifiers(JavaSQL.itemsS);

        //Adds the data to the table
        for (FieldOfWork FW : FWs) {
            model.addRow(new Object[]{
                FW.getFieldID(),
                FW.getFieldName(),
                FW.getCategory()
            });
        }
    }

    private void internshipProgramButtonActionPerformed(List<InternshipProgram> IPs) {
        DefaultTableModel model = (DefaultTableModel) displayTable.getModel();
        
        //Clears the table rows
        model.setRowCount(0);

        //Sets the column headers
        model.setColumnIdentifiers(JavaSQL.itemsS);

        //Adds the data to the table
        for (InternshipProgram IP : IPs) {
            model.addRow(new Object[]{
                IP.getProgramID(),
                IP.getProgramName(),
                IP.getFieldID(),
                IP.getBranchID(),
                IP.getInStartDate(),
                IP.getInEndDate(),
                IP.getApStartDate(),
                IP.getApEndDate(),
                IP.getReqYrLvl(),
                IP.getStatus()
            });
        }
    }

    private void internshipBranchButtonActionPerformed(List<InternshipBranch> IBs) {
        DefaultTableModel model = (DefaultTableModel) displayTable.getModel();
        
        //Clears the table rows
        model.setRowCount(0);

        //Sets the column headers
        model.setColumnIdentifiers(JavaSQL.itemsS);

        //Adds the data to the table
        for (InternshipBranch IB : IBs) {
            model.addRow(new Object[]{
                IB.getBranchID(),
                IB.getBranchName(),
                IB.getLocation()
            });
        }
    }
}
