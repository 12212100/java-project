package studyplanner;

import java.util.*;

class StudyTask1{
    String subject;
    String topic;
    boolean isCompleted;

    public StudyTask1(String subject, String topic) {
        this.subject = subject;
        this.topic = topic;
        this.isCompleted = false;
    }

    public void markCompleted() {
        this.isCompleted = true;
    }
    public String toString() {
        return "Subject: " + subject + ", Topic: " + topic + ", Completed: " + (isCompleted ? "Yes" : "No");
    }
}
public class StudyPlanner2 {
    static Scanner scanner = new Scanner(System.in);
    static List<StudyTask> taskList = new ArrayList<>();

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n=== Study Planner Menu ===");
            System.out.println("1. Add Study Task");
            System.out.println("2. View All Tasks");
            System.out.println("3. Mark Task as Completed");
            System.out.println("4. View Progress");
            System.out.println("5. Exit");
            System.out.println("6. Remove Task");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    addTask();
                    break;
                case 2:
                    viewTasks();
                    break;
                case 3:
                    markTaskCompleted();
                    break;
                case 4:
                    viewProgress();
                    break;
                case 5:
                    System.out.println("Exiting Study Planner. Good luck with your studies!");
                    break;
                case 6:
                    removeTask();
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 5);
    }

    public static void addTask() {
        System.out.print("Enter subject: ");
        String subject = scanner.nextLine();
        System.out.print("Enter topic: ");
        String topic = scanner.nextLine();

        StudyTask task = new StudyTask(subject, topic);
        taskList.add(task);
        System.out.println("Task added successfully.");
    }

    public static void viewTasks() {
        if (taskList.isEmpty()) {
            System.out.println("No study tasks added yet.");
            return;
        }

        System.out.println("\n--- All Study Tasks ---");
        int index = 1;
        for (StudyTask task : taskList) {
            System.out.println(index + ". " + task);
            index++;
        }
    }

    public static void markTaskCompleted() {
        viewTasks();
        if (taskList.isEmpty()) return;

        System.out.print("Enter task number to mark as completed: ");
        int taskNum = scanner.nextInt();
        scanner.nextLine();

        if (taskNum > 0 && taskNum <= taskList.size()) {
            taskList.get(taskNum - 1).markCompleted();
            System.out.println("Task marked as completed.");
        } else {
            System.out.println("Invalid task number.");
        }
    }

    public static void viewProgress() {
        int total = taskList.size();
        long completed = taskList.stream().filter(t -> t.isCompleted).count();

        System.out.println("\n--- Progress Report ---");
        System.out.println("Total Tasks: " + total);
        System.out.println("Completed Tasks: " + completed);
        System.out.println("Pending Tasks: " + (total - completed));

        if (total > 0) {
            double percentage = (completed * 100.0) / total;
            System.out.printf("Completion Percentage: %.2f%%\n", percentage);
        }
    }


    public static void removeTask() {
        viewTasks();
        if (taskList.isEmpty()) return;

        System.out.print("Enter task number to remove: ");
        int taskNum = scanner.nextInt();
        scanner.nextLine();

        if (taskNum > 0 && taskNum <= taskList.size()) {
            taskList.remove(taskNum - 1);
            System.out.println("Task removed successfully.");
        } else {
            System.out.println("Invalid task number.");
        }
    }
}

