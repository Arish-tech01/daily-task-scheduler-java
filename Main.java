// Starter/academic daily task scheduler. Compile and run: javac Main.java && java Main
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        List<String> tasks = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n1. Add task  2. View tasks  3. Exit");
            System.out.print("Choose: ");
            String choice = scanner.nextLine().trim();
            if (choice.equals("1")) {
                System.out.print("Task: ");
                tasks.add(scanner.nextLine());
            } else if (choice.equals("2")) {
                if (tasks.isEmpty()) System.out.println("No tasks yet.");
                for (int i = 0; i < tasks.size(); i++) {
                    System.out.println((i + 1) + ". " + tasks.get(i));
                }
            } else if (choice.equals("3")) {
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
        scanner.close();
    }
}
