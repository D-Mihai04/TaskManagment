package DataAccess;
import BusinessLogic.TaskManagement;
import GraphicalUserInterface.TaskView;
import Models.Employee;
import Models.Task;
import java.io.*;
import java.util.ArrayList;
import java.util.Map;

public class DataPersistance {
    public static void serialize(TaskManagement taskManagement, String filename,TaskView taskView) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(taskManagement.getEmployees());
            oos.writeObject(taskManagement.getTasks());
            oos.writeObject(taskManagement.getEmployeesMap());
            oos.writeObject(taskManagement.getCompletedTasks());

            taskView.showMessage("Saved successfully");
        } catch (IOException e) {
            taskView.showMessage("Error saving data");
            e.printStackTrace();
        }
    }

    public static void deserialize(TaskManagement taskManagement, String filename,TaskView taskView) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            taskManagement.setEmployees((ArrayList<Employee>) ois.readObject());
            taskManagement.setTasks((ArrayList<Task>) ois.readObject());
            taskManagement.setEmployeesMap((Map<Employee, ArrayList<Task>>) ois.readObject());
            taskManagement.setCompletedTasks((ArrayList<Task>) ois.readObject());

            taskView.showMessage("Loaded successfully");

        } catch (IOException | ClassNotFoundException e) {
            taskView.showMessage("Error loading data");
            e.printStackTrace();
        }
    }
}

