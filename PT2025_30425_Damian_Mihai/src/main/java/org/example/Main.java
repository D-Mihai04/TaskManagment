package org.example;
import BusinessLogic.Model;
import BusinessLogic.TaskManagement;
import GraphicalUserInterface.TaskView;


public class Main {
    public static void main(String[] args) {
        TaskView taskView = new TaskView();
        Model model = new Model();
        TaskManagement taskManagement = new TaskManagement(model,taskView);
    }
}

