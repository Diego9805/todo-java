import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> tasks = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("Nueva tarea: ");
            String task = sc.nextLine();
            tasks.add(task);
            System.out.println(tasks);
        }
    }
}