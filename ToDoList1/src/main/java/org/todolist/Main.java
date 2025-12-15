package org.todolist;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);


        TaskManager.loadFromFile();

        int choice;

        do {
            System.out.println("\n=== TASK ORGANIZER ===");
            System.out.println("1. Add task");
            System.out.println("2. Show all tasks");
            System.out.println("3. Mark task as DONE");
            System.out.println("4. Filter by category");
            System.out.println("5. Sort by priority");
            System.out.println("6. Edit task");
            System.out.println("7. Delete task");
            System.out.println("8. Save & Exit");

            choice = TaskManager.readInt(scanner, "Choose option: ");

            switch (choice) {

                case 1:
                    addTaskMenu(scanner);
                    break;

                case 2:
                    TaskManager.showAllTasks();
                    break;

                case 3:
                    int index = TaskManager.readInt(scanner, "Task number: ") - 1;
                    TaskManager.markTaskAsDone(index);
                    break;

                case 4:
                    scanner.nextLine();
                    System.out.print("Category: ");
                    String category = scanner.nextLine();
                    TaskManager.filterByCategory(category);
                    break;

                case 5:
                    TaskManager.sortByPriority();
                    break;

                case 6:
                    editTaskMenu(scanner);
                    break;

                case 7:
                    int delIndex = TaskManager.readInt(scanner, "Task number: ") - 1;
                    TaskManager.deleteTask(delIndex);
                    break;

                case 8:
                    TaskManager.saveToFile();
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option.");
            }

        } while (choice != 8);
    }

    // ---------------- ADD TASK MENU ----------------
    private static void addTaskMenu(Scanner scanner) {

        scanner.nextLine();

        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Description: ");
        String description = scanner.nextLine();

        int priority = TaskManager.readInt(scanner, "Priority (1-5): ");
        scanner.nextLine();

        System.out.print("Category: ");
        String category = scanner.nextLine();

        System.out.print("Due date: ");
        String dueDate = scanner.nextLine();

        System.out.print("Creation date: ");
        String creationDate = scanner.nextLine();

        int estimatedTime = TaskManager.readInt(scanner, "Estimated time (hours): ");
        scanner.nextLine();

        System.out.print("Tags: ");
        String tags = scanner.nextLine();

        System.out.print("Assigned to: ");
        String assignedTo = scanner.nextLine();

        Task task = new Task(
                name,
                description,
                priority,
                category,
                dueDate,
                creationDate,
                estimatedTime,
                tags,
                assignedTo
        );

        TaskManager.addTask(task);
        System.out.println("Task added.");
    }

    // ---------------- EDIT TASK MENU ----------------
    private static void editTaskMenu(Scanner scanner) {

        int taskIndex = TaskManager.readInt(scanner, "Task number: ") - 1;
        scanner.nextLine();

        System.out.println("1. Edit name");
        System.out.println("2. Edit description");
        System.out.println("3. Edit category");
        System.out.println("4. Edit due date");

        int option = TaskManager.readInt(scanner, "Choose field: ");
        scanner.nextLine();

        System.out.print("New value: ");
        String newValue = scanner.nextLine();

        TaskManager.editTask(taskIndex, option, newValue);
    }
}
