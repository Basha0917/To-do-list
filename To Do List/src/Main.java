import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TaskManager manager = new TaskManager();

        try (Scanner scanner = new Scanner(System.in)) {
            int choice;

            do {
                System.out.println("\n==== TO-DO LIST ====");
                System.out.println("1. Add Task");
                System.out.println("2. Mark Task as Done");
                System.out.println("3. Show Tasks");
                System.out.println("0. Exit");
                System.out.print("Enter choice: ");
                choice = scanner.nextInt();
                scanner.nextLine(); // consume newline

                switch (choice) {
                    case 1 -> {
                        System.out.print("Enter task: ");
                        String task = scanner.nextLine();
                        manager.addTask(task);
                    }
                    case 2 -> {
                        manager.showTasks();
                        System.out.print("Enter task number to mark done: ");
                        int num = scanner.nextInt();
                        manager.markTaskDone(num - 1);
                    }
                    case 3 -> manager.showTasks();
                    case 0 -> System.out.println("Goodbye!");
                    default -> System.out.println("Invalid choice!");
                }
            } while (choice != 0);
        }
    }
}


