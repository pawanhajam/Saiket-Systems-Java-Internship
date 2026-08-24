import java.util.ArrayList;
import java.util.Scanner;

class Task {

    String title;
    boolean completed;

    public Task(String title) {
        this.title = title;
        this.completed = false;
    }

    public void markAsCompleted() {
        completed = true;
    }

    public void displayTask(int number) {
        if (completed) {
            System.out.println(number + ". [Completed] " + title);
        } else {
            System.out.println(number + ". [Pending] " + title);
        }
    }
}

public class TodoListApplication {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ArrayList<Task> tasks = new ArrayList<>();

        boolean running = true;

        System.out.println("===== TO-DO LIST APPLICATION =====");

        while (running) {

            System.out.println("\n1. Add Task");
            System.out.println("2. Mark Task as Completed");
            System.out.println("3. Display All Tasks");
            System.out.println("4. Exit");

            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter task title: ");
                    String title = scanner.nextLine();

                    Task newTask = new Task(title);
                    tasks.add(newTask);

                    System.out.println("Task added successfully!");
                    break;

                case 2:
                    if (tasks.isEmpty()) {
                        System.out.println("No tasks available.");
                    } else {
                        System.out.println("\nYour Tasks:");

                        for (int i = 0; i < tasks.size(); i++) {
                            tasks.get(i).displayTask(i + 1);
                        }

                        System.out.print("Enter task number to mark as completed: ");
                        int taskNumber = scanner.nextInt();

                        if (taskNumber > 0 && taskNumber <= tasks.size()) {
                            tasks.get(taskNumber - 1).markAsCompleted();
                            System.out.println("Task marked as completed!");
                        } else {
                            System.out.println("Invalid task number.");
                        }
                    }
                    break;

                case 3:
                    if (tasks.isEmpty()) {
                        System.out.println("Your to-do list is empty.");
                    } else {
                        System.out.println("\n===== YOUR TO-DO LIST =====");

                        for (int i = 0; i < tasks.size(); i++) {
                            tasks.get(i).displayTask(i + 1);
                        }
                    }
                    break;

                case 4:
                    System.out.println("Thank you for using the To-Do List!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }

        scanner.close();
    }
}