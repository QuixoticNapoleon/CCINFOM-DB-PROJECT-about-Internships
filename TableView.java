import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Window;
import java.awt.event.ActionEvent;
import java.time.LocalDate;
import java.time.Month;
import java.time.Year;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.JToggleButton;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

/**
 * Table view for managing internship application records.
 */
public class TableView extends JPanel {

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
    private JButton viewIndexButton;
    private JComboBox<String> filterButton;
    private JTable displayTable;
    private JScrollPane tableScrollPane;

    public TableView() {
        initComponents();
    }

    private void initComponents() {
        setBackground(MainView.BACKGROUND_COLOR);
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setLayout(new BorderLayout());

        titleLabel = new JLabel("Unpaid Internship App", SwingConstants.LEFT);
        titleLabel.setFont(new Font("Calibri", Font.PLAIN, 24));
        titleLabel.setForeground(MainView.TEXT_COLOR);
        titleLabel.setHorizontalTextPosition(SwingConstants.RIGHT);

        titlePanel = new JPanel();
        titlePanel.setBackground(MainView.BACKGROUND_COLOR);
        GroupLayout titlePanelLayout = new GroupLayout(titlePanel);
        titlePanel.setLayout(titlePanelLayout);
        titlePanelLayout.setHorizontalGroup(
            titlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(titleLabel, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        titlePanelLayout.setVerticalGroup(
            titlePanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addComponent(titleLabel, GroupLayout.DEFAULT_SIZE, 54, Short.MAX_VALUE)
        );
        titlePanel.setOpaque(false); //effect the color within the titlePanel (might change)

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

        viewIndexButton = createActionButton("View Index");
        viewIndexButton.addActionListener(this::viewIndexButtonActionPerformed);

        ButtonGroup recordButtonGroup = new ButtonGroup();
        recordButtonGroup.add(studentButton);
        recordButtonGroup.add(academicButton);
        recordButtonGroup.add(fieldOfWorkButton);
        recordButtonGroup.add(internshipProgramButton);
        recordButtonGroup.add(internshipBranchButton);

        recordPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 8));
        recordPanel.setBackground(MainView.BACKGROUND_COLOR);
        recordPanel.setOpaque(false); // might change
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
        filterButton = null;

        functionPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 20));
        functionPanel.setOpaque(false);
        functionPanel.setPreferredSize(new Dimension(95, HEIGHT));
        functionPanel.add(addButton);
        functionPanel.add(deleteButton);
        functionPanel.add(updateButton);
        add(functionPanel, BorderLayout.WEST);

        DefaultTableModel tableModel = new DefaultTableModel(
            new Object[][] {},
            new String[] {"       ", "       ", "       ", "       "}
        );
        displayTable = new JTable(tableModel);
        displayTable.setBackground(MainView.BACKGROUND_COLOR);
        displayTable.setShowGrid(true);
        displayTable.setGridColor(MainView.BORDER_COLOR);
        displayTable.setBorder(BorderFactory.createLineBorder(MainView.BORDER_COLOR,2));
        displayTable.setForeground(MainView.TEXT_COLOR);
        displayTable.getTableHeader().setResizingAllowed(false);
        displayTable.getTableHeader().setReorderingAllowed(false);

        tableScrollPane = new JScrollPane(displayTable);
        tableScrollPane.setBorder(BorderFactory.createLineBorder(MainView.BORDER_COLOR));
        tableScrollPane.setBackground(MainView.BACKGROUND_COLOR);
        add(tableScrollPane, BorderLayout.CENTER);
    }

    private JToggleButton createRecordButton(String text) {
        JToggleButton button = new JToggleButton(text);
        button.setBackground(MainView.BACKGROUND_COLOR);
        button.setFont(new Font("Calibri", Font.PLAIN, 14));
        button.setForeground(MainView.TEXT_COLOR);
        button.setBorder(BorderFactory.createLineBorder(MainView.BORDER_COLOR, 2));
        button.setPreferredSize(new Dimension(132, 33));
        button.setFocusPainted(false); //changes how the button will look after clicking (might change)
        return button;
    }

    private JButton createActionButton(String text) {
        JButton button = new JButton(text);
        button.setBackground(MainView.BACKGROUND_COLOR);
        button.setFont(new Font("Calibri", Font.PLAIN, 14));
        button.setForeground(MainView.TEXT_COLOR);
        button.setBorder(BorderFactory.createLineBorder(MainView.BORDER_COLOR, 2));
        button.setPreferredSize(new Dimension(92, 33));
        button.setFocusPainted(false);
        return button;
    }

    private JDialog createPopUpDialog(String title) {
        Window parent = SwingUtilities.getWindowAncestor(this);
        JDialog popupDialog = new JDialog(parent, title);
        popupDialog.setSize(750, 450);
        popupDialog.setLocationRelativeTo(parent);
        popupDialog.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        return popupDialog;
    }

    private void addButtonActionPerformed(java.awt.event.ActionEvent event) {

        String[] columns = null; //set up array for data fields
        HashMap<String,JTextField> inputs = new HashMap<>(); //hash map of data fields and text fields
        HashMap<String,String> newData = new HashMap<>(); //hash map of filled up data fields and their columns as keys
        String tableName = null; //string for table name
        
        //data fields for user to fill
        if(studentButton.isSelected()){
            columns = JavaSQL.itemsS;
            tableName = Controller.STUDENT;
        } else if (academicButton.isSelected()){
            columns = JavaSQL.itemsAD;
            tableName = Controller.ACADEMIC_DEGREE;
        } else if (fieldOfWorkButton.isSelected()){
            columns = JavaSQL.itemsF;
            tableName = Controller.FIELD_OF_WORK;
        } else if (internshipProgramButton.isSelected()){
            columns = JavaSQL.itemsIP;
            tableName = Controller.INTERNSHIP_PROGRAM;
        } else if (internshipBranchButton.isSelected()){
            columns = JavaSQL.itemsIB;
            tableName = Controller.INTERNSHIP_BRANCH;
        } 
      
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel,BoxLayout.Y_AXIS));
        panel.setBackground(MainView.BACKGROUND_COLOR);
        JLabel addRecordsLabel = new JLabel("Add Record");
        addRecordsLabel.setFont(new Font("Calibri", Font.PLAIN, 24));
        addRecordsLabel.setForeground(MainView.TEXT_COLOR);
        panel.add(addRecordsLabel);

        //Boolean isID = true;
        for(String column : columns){

            //for loop to gather columns and text fields

            /*if (isID){
                isID = false;
                continue;
            }*/
            JPanel dataField = new JPanel();
            dataField.setLayout(new FlowLayout());
            dataField.setBackground(MainView.BACKGROUND_COLOR);
            JLabel data = new JLabel(column + ": ");
            data.setFont(new Font("Calibri", Font.PLAIN, 24));
            data.setForeground(MainView.TEXT_COLOR);
            JTextField dataToAdd = new JTextField(column);

            dataField.add(data);
            dataField.add(dataToAdd);
            panel.add(dataField);
            inputs.put(column,dataToAdd);
        }

        //creates the popup Window
        JDialog popupDialog = createPopUpDialog("Add Record");
        popupDialog.add(panel);
        popupDialog.setVisible(true);


        //panel.setVisible(true);

        int result = JOptionPane.showConfirmDialog(popupDialog,new JScrollPane(panel),"Add Records", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        //option pane for verification
        popupDialog.setVisible(false);

        if (result == JOptionPane.OK_OPTION) {
            for (Map.Entry<String, JTextField> entry : inputs.entrySet()) {
                newData.put(entry.getKey(), entry.getValue().getText().trim());
                //for loop to gather columns and the user-inputted text
            }

            Controller.addRecord(tableName, newData); //i'm also thinking about if we can call the JavaSQL methods here instead of returning the HashMap of new data
            popupDialog.dispose();
        }
        
    }

    private void deleteButtonActionPerformed(java.awt.event.ActionEvent event) {

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel,BoxLayout.Y_AXIS));
        panel.setBackground(MainView.BACKGROUND_COLOR);
        JLabel deleteRecordsLabel = new JLabel("Delete Records");
        deleteRecordsLabel.setFont(new Font("Calibri", Font.PLAIN, 24));
        deleteRecordsLabel.setForeground(MainView.TEXT_COLOR);
        panel.add(deleteRecordsLabel);
        String tableName = null; //string for table name

        if(studentButton.isSelected()){
            tableName = Controller.STUDENT;
        } else if (academicButton.isSelected()){
            tableName = Controller.ACADEMIC_DEGREE;
        } else if (fieldOfWorkButton.isSelected()){
            tableName = Controller.FIELD_OF_WORK;
        } else if (internshipProgramButton.isSelected()){
            tableName = Controller.INTERNSHIP_PROGRAM;
        } else if (internshipBranchButton.isSelected()){
            tableName = Controller.INTERNSHIP_BRANCH;
        } 

        //ask for data id and name to delete
        JPanel dataID = new JPanel();
        dataID.setBackground(MainView.BACKGROUND_COLOR);
        JLabel idLabel = new JLabel("Data ID: ");
        idLabel.setFont(new Font("Calibri", Font.PLAIN, 24));
        idLabel.setForeground(MainView.TEXT_COLOR);
        JTextField idTextField = new JTextField("Data ID");
        dataID.add(idLabel);
        dataID.add(idTextField);
        panel.add(dataID);

        JDialog popupDialog = createPopUpDialog("Delete Record");
        popupDialog.add(panel);
        popupDialog.setVisible(true);

        //option pane to verify
        int result = JOptionPane.showConfirmDialog(panel,new JScrollPane(panel),"Add Records", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        popupDialog.setVisible(false);

        if(result == JOptionPane.OK_OPTION){
            Controller.deleteRecord(tableName, idTextField.getText().trim());
            popupDialog.dispose();
        }
      
    }

    private void updateButtonActionPerformed(java.awt.event.ActionEvent event) {
 
        HashMap<String, HashMap<String,String>> toUpdate = new HashMap<>(); //string is the id to update and the hash map is what should the id be updated to

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel,BoxLayout.Y_AXIS));
        panel.setBackground(MainView.BACKGROUND_COLOR);
        JLabel updateRecordsLabel = new JLabel("Update Records");
        updateRecordsLabel.setFont(new Font("Calibri", Font.PLAIN, 24));
        updateRecordsLabel.setForeground(MainView.TEXT_COLOR);
        panel.add(updateRecordsLabel);
        String tableName = null; //string for table name


        //asking user for data id as part 1 of the process
        JPanel dataID = new JPanel();
        dataID.setBackground(MainView.BACKGROUND_COLOR);
        JLabel idLabel = new JLabel("Data ID: ");
        idLabel.setFont(new Font("Calibri", Font.PLAIN, 24));
        idLabel.setForeground(MainView.TEXT_COLOR);
        
        JTextField idTextField = new JTextField("Data ID");
        dataID.add(idLabel);
        dataID.add(idTextField);
        panel.add(dataID);

        JDialog popupDialog = createPopUpDialog("Update Record");
        popupDialog.add(panel);
        popupDialog.setVisible(true);

        int result = JOptionPane.showConfirmDialog(panel,new JScrollPane(panel),"Add Records", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        String idToUpdate = null;

        if(result == JOptionPane.OK_OPTION){
            idToUpdate = idTextField.getText().trim();
        }
        //confirming user input

        String[] columns = null;
        HashMap<String,JTextField> inputs = new HashMap<>();
        HashMap<String,String> updatedData = new HashMap<>();

        if(studentButton.isSelected()){
            tableName = Controller.STUDENT;
            columns = JavaSQL.itemsS;
        } else if (academicButton.isSelected()){
            tableName = Controller.ACADEMIC_DEGREE;
            columns = JavaSQL.itemsAD;
        } else if (fieldOfWorkButton.isSelected()){
            tableName = Controller.FIELD_OF_WORK;
            columns = JavaSQL.itemsF;
        } else if (internshipProgramButton.isSelected()){
            tableName = Controller.INTERNSHIP_PROGRAM;
            columns = JavaSQL.itemsIP;
        } else if (internshipBranchButton.isSelected()){
            tableName = Controller.INTERNSHIP_BRANCH;
            columns = JavaSQL.itemsIB;
        }
        popupDialog.setVisible(false); 

        //asking user for the new data as part 2 of the process
        JPanel updatePanel = new JPanel();
        updatePanel.setLayout(new BoxLayout(panel,BoxLayout.Y_AXIS));
        updatePanel.add(updateRecordsLabel);
        updatePanel.setBackground(MainView.BACKGROUND_COLOR);
        popupDialog.setContentPane(updatePanel);
        popupDialog.revalidate();
        popupDialog.repaint();

        //Boolean isID = true;
        for(String column : columns){

            //for loop similar to add data implementation
            /*if (isID){
                isID = false;
                continue;
            }*/
            JPanel dataField = new JPanel();
            dataField.setLayout(new FlowLayout());
            dataField.setBackground(MainView.BACKGROUND_COLOR);
            JLabel data = new JLabel(column + ": ");
            data.setFont(new Font("Calibri", Font.PLAIN, 24));
            data.setForeground(MainView.TEXT_COLOR);
            JTextField dataToAdd = new JTextField(column);

            dataField.add(data);
            dataField.add(dataToAdd);
            updatePanel.add(dataField);
            inputs.put(column,dataToAdd);
        }

        popupDialog.setVisible(true);

        result = JOptionPane.showConfirmDialog(updatePanel,new JScrollPane(updatePanel),"Add Records", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        //option pane for verification
        popupDialog.setVisible(false);

        if (result == JOptionPane.OK_OPTION) {
            for (Map.Entry<String, JTextField> entry : inputs.entrySet()) {
                updatedData.put(entry.getKey(), entry.getValue().getText().trim());
                //saving data
            }

            toUpdate.put(idToUpdate,updatedData); //placing data to update in hashmap
            popupDialog.dispose();
        }
        
    }

    private JComboBox<String> filterBox(String text) {
        JComboBox<String> box = null;
        List<String> options = null;

        if(studentButton.isSelected()){
            //filter by uni

            String[] filterOptions = {"University", "Degree Program ID"};
            int filterChoice = JOptionPane.showOptionDialog(this, "Filter by University or Degree Program ID", "Filter Options", JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, filterOptions, filterOptions[0]);

            if (filterChoice == 0) {
                options = Controller.getFilterOptions("student_university");
            } else {
                options = Controller.getFilterOptions("student_degree");
            }
        } else if (academicButton.isSelected()){
            //filter by field of work

            options = Controller.getFilterOptions("academic_degree"); //i think i need a method in the controller to return an array of filter options, can be ArrayList; I'll just change it
        } else if (fieldOfWorkButton.isSelected()){
            //filter by category abbreviation

            options = Controller.getFilterOptions("category_abbreviation"); //i think i need a method in the controller to return an array of filter options, can be ArrayList; I'll just change it
        } else if (internshipProgramButton.isSelected()){
            //filter by field of work

            options = Controller.getFilterOptions("internship_program"); //i think i need a method in the controller to return an array of filter options, can be ArrayList; I'll just change it
        } else if (internshipBranchButton.isSelected()){
            //filter by city

            options = Controller.getFilterOptions("internship_branch"); //i think i need a method in the controller to return an array of filter options, can be ArrayList; I'll just change it
        }
        
        
        box = new JComboBox<>(options.toArray(new String[0]));
        box.setBackground(MainView.BACKGROUND_COLOR);
        box.setFont(new Font("Calibri", Font.PLAIN, 14));
        box.setForeground(MainView.TEXT_COLOR);
        box.setBorder(BorderFactory.createLineBorder(MainView.BORDER_COLOR, 2));
        box.setPreferredSize(new Dimension(92, 33));

        return box;
    }

    //action buttons for the table view
    private void studentButtonActionPerformed(List<Student> students) {
        if (filterButton == null) {
            filterButton = filterBox("Filter");
            filterButton.addActionListener(event -> filterActionPerformed(event, filterButton.getSelectedItem().toString()));
            functionPanel.add(filterButton);
        }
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
        if (filterButton == null) {
            filterButton = filterBox("Filter");
            filterButton.addActionListener(event -> filterActionPerformed(event, filterButton.getSelectedItem().toString()));
            functionPanel.add(filterButton);
        }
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
        if (filterButton == null) {
            filterButton = filterBox("Filter");
            filterButton.addActionListener(event -> filterActionPerformed(event, filterButton.getSelectedItem().toString()));
            functionPanel.add(filterButton);
        }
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
        if (filterButton == null) {
            filterButton = filterBox("Filter");
            filterButton.addActionListener(event -> filterActionPerformed(event, filterButton.getSelectedItem().toString()));
            functionPanel.add(filterButton);
        }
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
        if (filterButton == null) {
            filterButton = filterBox("Filter");
            filterButton.addActionListener(event -> filterActionPerformed(event, filterButton.getSelectedItem().toString()));
            functionPanel.add(filterButton);
        }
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

    private void reportsButtonActionPerformed(ActionEvent event) {
        // TODO: generate a report.

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel,BoxLayout.Y_AXIS));
        JToggleButton availInternships = createRecordButton("Available Internships");
        JToggleButton programPeriod = createRecordButton("Internship Program Period");
        ButtonGroup reportButtonGroup = new ButtonGroup();
        reportButtonGroup.add(availInternships);
        reportButtonGroup.add(programPeriod);
        panel.add(availInternships);
        panel.add(programPeriod);

        JLabel idNumber = new JLabel("Type your ID Number: ");
        idNumber.setFont(new Font("Calibri", Font.PLAIN, 24));
        JTextField idNumberField = new JTextField("ID Number");
        panel.add(idNumber);
        panel.add(idNumberField);

        JComboBox<String> months = new JComboBox<>(new String[]{"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"});
        months.setBackground(MainView.BACKGROUND_COLOR);
        panel.add(months);

        Window parent = SwingUtilities.getWindowAncestor(this);
        JDialog popupDialog = new JDialog(parent, "Generate Reports");
        popupDialog.setSize(750, 450);
        popupDialog.setContentPane(panel);
        popupDialog.setVisible(true);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMMM", Locale.ENGLISH);
        Month month = Month.from(formatter.parse(months.getSelectedItem().toString()));
        LocalDate date = LocalDate.of(Year.now().getValue(), month, 1);
        availInternships.addActionListener(event1->internshipProgramReports(JavaSQL.getAvailInternRecoRep(date, Integer.parseInt(idNumberField.getText().trim()))));
        programPeriod.addActionListener(event1->internshipProgramPeriodReports(JavaSQL.getInternProgPeriodRep(date)));
    }

    private void internshipProgramReports(List<InternshipProgram> IPs) {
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

    private void internshipProgramPeriodReports(List<SecondStoredProcedure> IPs) {
        DefaultTableModel model = (DefaultTableModel) displayTable.getModel();
        
        //Clears the table rows
        model.setRowCount(0);

        //Sets the column headers
        model.setColumnIdentifiers(JavaSQL.itemsS);

        //Adds the data to the table
        for (SecondStoredProcedure IP : IPs) {
            model.addRow(new Object[]{
                IP.getFieldID(),
                IP.getFieldName(),
                IP.getBranchID(),
                IP.getBranchName(),
                IP.getLocation(),
                IP.getCountPrograms()
            });
        }
    }

    private void viewIndexButtonActionPerformed(ActionEvent event) {

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel,BoxLayout.Y_AXIS));
        JLabel viewIndexLabel = new JLabel("View Index: ");
        viewIndexLabel.setFont(new Font("Calibri", Font.PLAIN, 24));
        JTextField viewIndexField = new JTextField("Index");
        panel.add(viewIndexLabel);
        panel.add(viewIndexField);

        Window parent = SwingUtilities.getWindowAncestor(this);
        JDialog popupDialog = new JDialog(parent, "View Index");
        popupDialog.setSize(400, 200);
        popupDialog.setContentPane(panel);
        popupDialog.setVisible(true);

        int result = JOptionPane.showConfirmDialog(panel,new JScrollPane(panel),"View Index", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        Object entry;

        if(result == JOptionPane.OK_OPTION){
            if(studentButton.isSelected()){
                entry = Controller.findStudent(Integer.parseInt(viewIndexField.getText().trim()));

                JLabel entryID = createEntryLabel("Student ID: " + ((Student) entry).getStudentID());
                JLabel entryName = createEntryLabel("Student Name: " + ((Student) entry).getStudentName());
                JLabel entryDegreeProgramID = createEntryLabel("Degree Program ID: " + ((Student) entry).getDegreeProgramID());
                JLabel entryAge = createEntryLabel("Age: " + ((Student) entry).getAge());
                JLabel entryLocation = createEntryLabel("Location: " + ((Student) entry).getLocation());
                JLabel entryUniversity = createEntryLabel("University: " + ((Student) entry).getUniversity());
                JLabel entryYearLevel = createEntryLabel("Year Level: " + ((Student) entry).getYearLevel());

                panel.add(entryID);
                panel.add(entryName); 
                panel.add(entryDegreeProgramID);
                panel.add(entryAge);
                panel.add(entryLocation);
                panel.add(entryUniversity);
                panel.add(entryYearLevel);
            } else if (academicButton.isSelected()){
                entry = Controller.findAcademicDegree(Integer.parseInt(viewIndexField.getText().trim()));

                JLabel entryID = createEntryLabel("Degree Program ID: " + ((AcademicDegreeProgram) entry).getDegreeProgramID());
                JLabel entryName = createEntryLabel("Degree Program Name: " + ((AcademicDegreeProgram) entry).getDegreeProgramName());
                JLabel entryFieldID = createEntryLabel("Field ID: " + ((AcademicDegreeProgram) entry).getFieldID());

                panel.add(entryID);
                panel.add(entryName);
                panel.add(entryFieldID);

            } else if (fieldOfWorkButton.isSelected()){
                entry = Controller.findFieldOfWork(Integer.parseInt(viewIndexField.getText().trim()));

                JLabel entryID = createEntryLabel("Field ID: " + ((FieldOfWork) entry).getFieldID());
                JLabel entryName = createEntryLabel("Field Name: " + ((FieldOfWork) entry).getFieldName());
                JLabel entryCategory = createEntryLabel("Category: " + ((FieldOfWork) entry).getCategory());

                panel.add(entryID);
                panel.add(entryName);
                panel.add(entryCategory);

            } else if (internshipProgramButton.isSelected()){
                entry = Controller.findInternshipProgram(Integer.parseInt(viewIndexField.getText().trim()));

                JLabel entryID = createEntryLabel("Internship Program ID: " + ((InternshipProgram) entry).getProgramID());
                JLabel entryName = createEntryLabel("Internship Program Name: " + ((InternshipProgram) entry).getProgramName());
                JLabel entryDescription = createEntryLabel("Description: " + ((InternshipProgram) entry).getFieldID());
                JLabel entryBranchID = createEntryLabel("Branch ID: " + ((InternshipProgram) entry).getBranchID());
                JLabel entryInStartDate = createEntryLabel("Internship Start Date: " + ((InternshipProgram) entry).getInStartDate());
                JLabel entryInEndDate = createEntryLabel("Internship End Date: " + ((InternshipProgram) entry).getInEndDate());
                JLabel entryApStartDate = createEntryLabel("Application Start Date: " + ((InternshipProgram) entry).getApStartDate());
                JLabel entryApEndDate = createEntryLabel("Application End Date: " + ((InternshipProgram) entry).getApEndDate());
                JLabel entryReqYrLvl = createEntryLabel("Required Year Level: " + ((InternshipProgram) entry).getReqYrLvl());
                JLabel entryStatus = createEntryLabel("Status: " + ((InternshipProgram) entry).getStatus());

                panel.add(entryID);
                panel.add(entryName);
                panel.add(entryDescription);
                panel.add(entryBranchID);
                panel.add(entryInStartDate);
                panel.add(entryInEndDate);
                panel.add(entryApStartDate);
                panel.add(entryApEndDate);
                panel.add(entryReqYrLvl);
                panel.add(entryStatus);

            } else if (internshipBranchButton.isSelected()){
                entry = Controller.findInternshipBranch(Integer.parseInt(viewIndexField.getText().trim()));

                JLabel entryID = createEntryLabel("Internship Branch ID: " + ((InternshipBranch) entry).getBranchID());
                JLabel entryName = createEntryLabel("Internship Branch Name: " + ((InternshipBranch) entry).getBranchName());
                JLabel entryLocation = createEntryLabel("Location: " + ((InternshipBranch) entry).getLocation());

                panel.add(entryID);
                panel.add(entryName);
                panel.add(entryLocation);

            } 
        }
    }

    private JLabel createEntryLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Calibri", Font.PLAIN, 24));
        label.setForeground(MainView.TEXT_COLOR);
        return label;
    }

    //filter action performed methods, separate from action buttons for safety and clarity

    private void filterActionPerformed(ActionEvent event, String selectedOption) {
        // Handle the filter action based on the selected option

        if(studentButton.isSelected()){
            studentFilterActionPerformed(JavaSQL.sViewSameUni(selectedOption));
        } else if (academicButton.isSelected()){
            academicFilterActionPerformed(JavaSQL.adViewSameField(Integer.parseInt(selectedOption)));
        } else if (fieldOfWorkButton.isSelected()){
            fieldOfWorkFilterActionPerformed(JavaSQL.fowViewSameCategory(selectedOption));
        } else if (internshipProgramButton.isSelected()){
            internshipProgramFilterActionPerformed(JavaSQL.ipViewSameField(Integer.parseInt(selectedOption)));
        } else if (internshipBranchButton.isSelected()){
            internshipBranchFilterActionPerformed(JavaSQL.ibViewSameLocation(selectedOption));
        }
    }

    private void studentFilterActionPerformed(List<Student> students){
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

    private void academicFilterActionPerformed(List<AcademicDegreeProgram> ADPs){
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

    private void fieldOfWorkFilterActionPerformed(List<FieldOfWork> FWs){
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

    private void internshipProgramFilterActionPerformed(List<InternshipProgram> IPs){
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

    private void internshipBranchFilterActionPerformed(List<InternshipBranch> IBs){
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
