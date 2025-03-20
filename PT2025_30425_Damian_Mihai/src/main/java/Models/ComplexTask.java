package Models;

import java.util.ArrayList;

public final class ComplexTask extends Task{

    ArrayList<Task> tasks;

    public ComplexTask(String name, int id, String status) {
        super(name, id, status);
        this.tasks = new ArrayList<>();
    }


    public int estimateDuration(){
        int duration = 0;
        for(Task task : tasks){
            duration += task.estimateDuration();
        }
        return duration;
    }

    public void addTask(Task task){
        tasks.add(task);
    }

    void deleteTask(Task task){
        tasks.remove(task);
    }

    public String getNames() {
        StringBuilder sb = new StringBuilder();
        for (Task task : tasks) {
            sb.append(task.getName()).append(", ");
        }
        return sb.toString();
    }



}
