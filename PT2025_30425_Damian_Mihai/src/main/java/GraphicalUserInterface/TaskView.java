package GraphicalUserInterface;
import BusinessLogic.TaskManagement;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class TaskView extends JFrame {
    // employees
    private final JLabel employeeNameLabel;
    private final JLabel employeeIdLabel;
    private final JTextField employeeIdTextField;
    private final JTextField employeeNameTextField;
    private final JTextArea taskListArea;

    // tasks
    private final JLabel taskNameLabel;
    private final JTextField taskNameTextField;
    private final JLabel taskStartHourLabel;
    private final JTextField taskStartHourTextField;
    private final JLabel taskEndHourLabel;
    private final JTextField taskEndHourTextField;
    private final JLabel TaskIdLabel;
    private final JTextField taskIdTextField;
    private final JLabel ComplexTaskId;
    private final JTextField complexTaskIdTextField;
    private final JLabel chosenTaskLabel;
    private final JTextField chosenTaskField;

    // buttons
    private final JButton addSimpleTaskButton;
    private final JButton addEmployeeButton;
    private final JButton viewTasksButton;
    private final JButton assignSimpleTaskButton;
    private final JButton assignComplexTaskButton;
    private final JButton Save;
    private final JButton Load;
    private final JButton WorkDuration;
    private final JButton ModifyStatusButton;
    private final JButton MoreThan40;


    // assign
    private JComboBox<String> employeeDropdown;
    private JList<String> taskList;
    private DefaultListModel<String> taskListModel;

    public TaskView() {
        setTitle("Task Management System");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));


        // main panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

        // employee panel
        JPanel employeePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        employeeNameLabel = new JLabel("Employee Name:");
        employeeIdLabel = new JLabel("Employee ID:");
        employeeNameTextField = new JTextField(15);
        employeeIdTextField = new JTextField(2);
        employeeDropdown = new JComboBox<>();
        addEmployeeButton = new JButton("Add Employee");

        employeePanel.add(employeeNameLabel);
        employeePanel.add(employeeNameTextField);
        employeePanel.add(employeeIdLabel);
        employeePanel.add(employeeIdTextField);
        employeePanel.add(new JLabel("Select Employee:"));
        employeePanel.add(employeeDropdown);
        employeePanel.add(addEmployeeButton);

        // task panel
        JPanel taskPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        taskNameLabel = new JLabel("Task Name:");
        taskNameTextField = new JTextField(15);
        taskStartHourLabel = new JLabel("Task Start Hour:");
        taskStartHourTextField = new JTextField(2);
        taskEndHourLabel = new JLabel("Task End Hour:");
        taskEndHourTextField = new JTextField(2);
        taskListModel = new DefaultListModel<>();
        taskList = new JList<>(taskListModel);
        taskList.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        TaskIdLabel = new JLabel("Task ID:");
        taskIdTextField = new JTextField(2);
        ComplexTaskId  = new JLabel("Complex Task ID:");
        complexTaskIdTextField = new JTextField(2);
        chosenTaskLabel = new JLabel("Chosen Task:");
        chosenTaskField = new JTextField(2);
        taskPanel.add(new JLabel("Select Task(s):"));
        taskPanel.add(new JScrollPane(taskList));
        addSimpleTaskButton = new JButton("Add Task");





        taskPanel.add(taskNameLabel);
        taskPanel.add(taskNameTextField);
        taskPanel.add(taskStartHourLabel);
        taskPanel.add(taskStartHourTextField);
        taskPanel.add(taskEndHourLabel);
        taskPanel.add(taskEndHourTextField);
        taskPanel.add(TaskIdLabel);
        taskPanel.add(taskIdTextField);
        taskPanel.add(ComplexTaskId);
        taskPanel.add(complexTaskIdTextField);
        taskPanel.add(addSimpleTaskButton);


        // buttons panel
        JPanel buttonPanel = new JPanel();


        viewTasksButton = new JButton("View Tasks");
        assignSimpleTaskButton = new JButton("Assign Simple Task");
        assignComplexTaskButton = new JButton("Assign Complex Task");
        Save = new JButton("save");
        Load = new JButton("load");
        WorkDuration = new JButton("Duration");
        ModifyStatusButton  = new JButton("Modify Status");
        MoreThan40 = new JButton("MoreThan40");



        buttonPanel.add(assignSimpleTaskButton);
        buttonPanel.add(assignComplexTaskButton);





        JPanel buttonPanel2 = new JPanel();
        buttonPanel2.add(viewTasksButton);
        buttonPanel2.add(WorkDuration);
        buttonPanel2.add(MoreThan40);



        JPanel buttonPanel3 = new JPanel();
        buttonPanel3.add(Save);
        buttonPanel3.add(Load);


        JPanel buttonPanel4 = new JPanel();
        buttonPanel4.add(chosenTaskLabel);
        buttonPanel4.add(chosenTaskField);
        buttonPanel4.add(ModifyStatusButton);



        taskListArea = new JTextArea(10, 30);
        taskListArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(taskListArea);

        mainPanel.add(employeePanel);
        mainPanel.add(taskPanel);
        mainPanel.add(buttonPanel);
        mainPanel.add(buttonPanel2);
        mainPanel.add(buttonPanel3);
        mainPanel.add(buttonPanel4);
        mainPanel.add(scrollPane);

        add(mainPanel, BorderLayout.CENTER);
        setVisible(true);
    }

    public void setAssignSimpleTaskButtonActionListener(ActionListener listener) {
        assignSimpleTaskButton.addActionListener(listener);
    }

    public void setModifyStatusButtonActionListener(ActionListener listener) {
        ModifyStatusButton.addActionListener(listener);
    }

    public void CalculateWorkDuration(ActionListener listener) {
        WorkDuration.addActionListener(listener);
    }

    public void setAssignComplexTaskButtonActionListener(ActionListener listener) {
        assignComplexTaskButton.addActionListener(listener);
    }

    public void setAddSimpleTaskButtonActionListener(ActionListener listener) {
        addSimpleTaskButton.addActionListener(listener);
    }

    public void setAddEmployeeButtonActionListener(ActionListener listener) {
        addEmployeeButton.addActionListener(listener);
    }

    public void setViewTasksButtonActionListener(ActionListener listener) {
        viewTasksButton.addActionListener(listener);
    }


    public String getEmployeeName() {
        return employeeNameTextField.getText();
    }

    public String getEmployeeId() {
        return employeeIdTextField.getText();
    }

    public String getTaskName() {
        return taskNameTextField.getText();
    }

    public String getTaskStartHour() {
        return taskStartHourTextField.getText();
    }

    public String getTaskEndHour() {
        return taskEndHourTextField.getText();
    }

    public String getTaskID() {
        return taskIdTextField.getText();
    }

    public void updateEmployeeList(String[] employees) {
        employeeDropdown.removeAllItems();
        for (String emp : employees) {
            employeeDropdown.addItem(emp);
        }
    }

    public void updateTaskList(String[] tasks) {
        taskListModel.clear();
        for (String task : tasks) {
            taskListModel.addElement(task);
        }
    }

    public String getSelectedEmployee() {
        return (String) employeeDropdown.getSelectedItem();
    }

    public String[] getSelectedTasks() {
        return taskList.getSelectedValuesList().toArray(new String[0]);
    }


    public void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }


    public void addMoreThan40ActionListener(ActionListener listener) {
        MoreThan40.addActionListener(listener);
    }

    public void setTaskListArea(String tasks) {
        taskListArea.setText(tasks);
    }

    public void addSaveButtonActionListener(ActionListener listener) {
        Save.addActionListener(listener);
    }

    public void addLoadButtonActionListener(TaskManagement.LoadDataListener loadDataListener) {
        Load.addActionListener(loadDataListener);
    }


    public String getComplexTaskID() {
        return complexTaskIdTextField.getText();
    }

    public String getChosenTaskID() {
        return chosenTaskField.getText();
    }
}



