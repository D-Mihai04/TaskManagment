package BusinessLogic;
import Models.Employee;
import Models.Task;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Map;

public class Model {



    public String MoreThan40(Map<Employee, ArrayList<Task>> employeesMap, ArrayList<Employee> Over40) {
        Over40.clear();
        StringBuilder message = new StringBuilder();

        for (Map.Entry<Employee, ArrayList<Task>> entry : employeesMap.entrySet()) {
            Employee employee = entry.getKey();
            int totalDuration = 0;

            for (Task task : entry.getValue()) {
                totalDuration += task.estimateDuration();
            }

            if (totalDuration >= 40) {
                Over40.add(employee);
            }
        }

        Over40.sort(Comparator.comparingInt(e -> {
            int total = 0;
            for (Task task : employeesMap.get(e)) {
                total += task.estimateDuration();
            }
            return total;
        }));

        for (Employee e : Over40) {
            int totalDuration = 0;
            for (Task task : employeesMap.get(e)) {
                totalDuration += task.estimateDuration();
            }

            message.append(e.getName()).append(" has work duration: ").append(totalDuration).append("\n");
        }

        return message.toString();
    }

//    public int getNrCompletedTasks(Map<Employee, ArrayList<Task>> employeesMap) {
//
//        int nrComplete = 0;
//
//        for (Map.Entry<Employee, ArrayList<Task>> entry : employeesMap.entrySet()) {
//            Employee employee = entry.getKey();
//            for (Task task : entry.getValue()) {
//                if (task.getStatus().equals("completed")) {
//                    nrComplete++;
//                }
//            }
//        }
//        return nrComplete;
//    }
//
//    public int getNrIncompleteTasks(Map<Employee, ArrayList<Task>> employeesMap) {
//
//
//        int nrIncomplete = 0;
//        for (Map.Entry<Employee, ArrayList<Task>> entry : employeesMap.entrySet()) {
//            Employee employee = entry.getKey();
//            for (Task task : entry.getValue()) {
//                if (task.getStatus().equals("incomplete")) {
//                    nrIncomplete++;
//                }
//            }
//        }
//        return nrIncomplete;
//    }

}


