import java.util.ArrayList;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> tasks = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("Nueva tarea: ");
            String task = sc.nextLine();
            tasks.add(task);
            System.out.println(tasks);
            try {
                FileWriter fw = new FileWriter("tasks.txt");
                for (String t : tasks) {
                    fw.write(t + "\n");
                }
                fw.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
            System.out.println("Total tareas: " + tasks.size());
        }

    }
}