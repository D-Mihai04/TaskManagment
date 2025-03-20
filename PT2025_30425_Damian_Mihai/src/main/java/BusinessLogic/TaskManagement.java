package BusinessLogic;
import DataAccess.DataPersistance;
import Models.ComplexTask;
import Models.Employee;
import Models.SimpleTask;
import Models.Task;
import GraphicalUserInterface.TaskView;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.*;

public class TaskManagement {
    private Model model;
    private TaskView taskView;
    private ArrayList<Task> tasks;
    private ArrayList<Employee> employees;
    private Map<Employee, ArrayList<Task>> employeesMap;
    private ArrayList<Task> completedTasks;
    private ArrayList<Employee> Over40;

    public TaskManagement(Model model, TaskView taskView) {
        this.taskView = taskView;
        this.model = model;
        this.employees = new ArrayList<>();
        this.tasks = new ArrayList<>();
        this.employeesMap = new HashMap<>();
        this.completedTasks = new ArrayList<>();
        this.Over40 = new ArrayList<>();

        this.taskView.setViewTasksButtonActionListener(new ViewTasksListener());
        this.taskView.setAddEmployeeButtonActionListener(new AddEmployeesToListListener());
        this.taskView.setAddSimpleTaskButtonActionListener(new AddSimpleTaskListener());
        this.taskView.setAssignSimpleTaskButtonActionListener(new AssignSimpleTaskListener());
        this.taskView.setAssignComplexTaskButtonActionListener(new AssignComplexTaskListener());
        this.taskView.addSaveButtonActionListener(new SaveDataListener());
        this.taskView.addLoadButtonActionListener(new LoadDataListener());
        this.taskView.CalculateWorkDuration(new CalculateEmployeeWorkDurationListener());
        this.taskView.setModifyStatusButtonActionListener(new ModifyStatusListener());
        this.taskView.addMoreThan40ActionListener(new SortMoreThan40Listener());
    }

    public void updateView() {
        String[] employeeNames = new String[employees.size()];
        for (int i = 0; i < employees.size(); i++) {
            employeeNames[i] = employees.get(i).getName();
        }
        taskView.updateEmployeeList(employeeNames);

        String[] taskNames = new String[tasks.size()];
        for (int i = 0; i < tasks.size(); i++) {
            taskNames[i] = tasks.get(i).getName();
        }
        taskView.updateTaskList(taskNames);
    }


    public ArrayList<Employee> getEmployees() {
        return employees;
    }

    public ArrayList<Task> getTasks() {
        return tasks;
    }

    public Map<Employee, ArrayList<Task>> getEmployeesMap() {
        return employeesMap;
    }

    public void setEmployees(ArrayList<Employee> employees) {
        this.employees = employees;
    }

    public void setTasks(ArrayList<Task> tasks) {
        this.tasks = tasks;
    }

    public void setEmployeesMap(Map<Employee, ArrayList<Task>> employeesMap) {
        this.employeesMap = employeesMap;
    }

    public ArrayList<Task> getCompletedTasks() {
        return completedTasks;
    }
    public void setCompletedTasks(ArrayList<Task> completedTasks) {
        this.completedTasks = completedTasks;

    }

    // functions
    public void addEmployee() {
        String name = taskView.getEmployeeName();
        int id = Integer.parseInt(taskView.getEmployeeId());
        employees.add(new Employee(id, name));
        updateView();
    }

    public void addSimpleTask() {
        String taskName = taskView.getTaskName();
        int startHour = Integer.parseInt(taskView.getTaskStartHour());
        int endHour = Integer.parseInt(taskView.getTaskEndHour());
        int id = Integer.parseInt(taskView.getTaskID());

        tasks.add(new SimpleTask(taskName, id, "incomplete", startHour, endHour));
        updateView();
    }



    public void modifyStatus() {
        String check = taskView.getChosenTaskID();
        if (check == null || check.equals("")) {
            taskView.showMessage("Please select an ID");
            return;
        }

        int chosenTask = Integer.parseInt(check);

        for (Map.Entry<Employee, ArrayList<Task>> entry : employeesMap.entrySet()) {

            Employee employee = entry.getKey();

            for (Task task : entry.getValue()) {
                if (task instanceof SimpleTask) {
                    if (chosenTask == task.getId() && task.getStatus().equals("incomplete")) {

                        ((SimpleTask) task).setStatus("complete");

                        taskView.showMessage("Completed simple task with id " + task.getId());

                    } else if (chosenTask == task.getId() && task.getStatus().equals("complete")) {

                        ((SimpleTask) task).setStatus("incomplete");

                        taskView.showMessage("Retry task with id " + task.getId());
                    }
                } else if (task instanceof ComplexTask) {
                    if (chosenTask == task.getId() && task.getStatus().equals("incomplete")) {

                        ((ComplexTask) task).setStatus("complete");

                        taskView.showMessage("Completed complex task with id " + task.getId());

                    } else if (chosenTask == task.getId() && task.getStatus().equals("complete")) {

                        ((ComplexTask) task).setStatus("incomplete");

                        taskView.showMessage("Retry complex task with id " + task.getId());
                    }
                }
            }
        }
    }



    public void assignSimpleTask() {
        String employeeName = taskView.getSelectedEmployee();
        String[] selectedTaskNames = taskView.getSelectedTasks();

        if (selectedTaskNames.length != 1) {
            taskView.showMessage("Select one task");
            return;
        }

        Employee selectedEmployee = null;
        for (Employee emp : employees) {
            if (emp.getName().equals(employeeName)) {
                selectedEmployee = emp;
                break;
            }
        }

        Task selectedTask = null;
        for (Task task : tasks) {
            if (task.getName().equals(selectedTaskNames[0])) {
                selectedTask = task;
                break;
            }
        }

        if (selectedEmployee != null && selectedTask != null) {
                employeesMap.putIfAbsent(selectedEmployee, new ArrayList<>());
                employeesMap.get(selectedEmployee).add(selectedTask);
                taskView.showMessage("Simple task with ID: " + selectedTask.getId() + " assigned to " + selectedEmployee.getName());
            }
    }

    public void assignComplexTask() {
        String employeeName = taskView.getSelectedEmployee();
        String[] selectedTaskNames = taskView.getSelectedTasks();
        int ID = Integer.parseInt(taskView.getComplexTaskID());

        if (selectedTaskNames.length < 2) {
            taskView.showMessage("Select at least 2 tasks");
            return;
        }

        Employee selectedEmployee = null;
        for (Employee emp : employees) {
            if (emp.getName().equals(employeeName)) {
                selectedEmployee = emp;
                break;
            }
        }

        if (selectedEmployee != null) {
            ComplexTask complexTask = new ComplexTask("Complex Task" + selectedEmployee.getName(), ID, "Incomplete");

            for (String taskName : selectedTaskNames) {
                for (Task task : tasks) {
                    if (task.getName().equals(taskName)) {
                        complexTask.addTask(task);
                        break;
                    }
                }
            }

            employeesMap.putIfAbsent(selectedEmployee, new ArrayList<>());
            employeesMap.get(selectedEmployee).add(complexTask);
            taskView.showMessage("Complex task with id " + ID +" assigned to " + selectedEmployee.getName());
        }
    }

    public void calculateEmployeeWorkDuration() {
        StringBuilder sb = new StringBuilder();

        int totalDuration = 0;
        for (Map.Entry<Employee, ArrayList<Task>> entry : employeesMap.entrySet()) {
            Employee employee = entry.getKey();
            totalDuration = 0;
            for (Task task : entry.getValue()) {
                if (task instanceof ComplexTask) {
                    totalDuration += ((ComplexTask) task).estimateDuration();
                } else if (task instanceof SimpleTask) {
                    totalDuration += ((SimpleTask) task).estimateDuration();
                }
            }

            sb.append(employee.getName()).append(" has worked for ").append(totalDuration).append(" hour(s)\n");
        }
        taskView.showMessage(sb.toString());

    }

    public void viewTasks() {
        StringBuilder sb = new StringBuilder();

        for (Map.Entry<Employee, ArrayList<Task>> entry : employeesMap.entrySet()) {
            Employee employee = entry.getKey();
            sb.append("Employee: ").append(employee.getName()).append(" (ID: ").append(employee.getId()).append(") | Tasks: ");

            for (Task task : entry.getValue()) {
                if (task instanceof SimpleTask) {
                    sb.append("Simple Task: ").append(task.getName())
                            .append(" (ID: ").append(task.getId()).append(")")
                            .append(" (Status: ").append(((SimpleTask) task).getStatus()).append(")");;
                } else if (task instanceof ComplexTask) {
                    sb.append("Complex Task: ").append(((ComplexTask) task).getNames())
                            .append(" (ID: ").append(task.getId()).append(")")
                            .append(" (Status: ").append(((ComplexTask) task).getStatus()).append(")");;
                }
                sb.append("; ");
            }
            sb.append("\n");

        }
        taskView.setTaskListArea(sb.toString());
    }

    public void saveData() {

        DataPersistance.serialize(this,"task_data.ser",taskView);
    }

    public void loadData() {

        DataPersistance.deserialize(this,"task_data.ser",taskView);
        updateView();
    }



    //buttons
    public class AddEmployeesToListListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            addEmployee();
        }
    }

    public class SortMoreThan40Listener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            taskView.showMessage(model.MoreThan40(employeesMap,Over40));

        }
    }



    public class AddSimpleTaskListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            addSimpleTask();
        }
    }

    public class ModifyStatusListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            modifyStatus();
        }
    }

    public class AssignSimpleTaskListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            assignSimpleTask();
        }
    }

    public class AssignComplexTaskListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            assignComplexTask();
        }
    }

    public class CalculateEmployeeWorkDurationListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            calculateEmployeeWorkDuration();
        }
    }

    public class ViewTasksListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            viewTasks();
        }
    }

    public class SaveDataListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            saveData();
        }
    }

    public class LoadDataListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            loadData();
        }
    }
}

