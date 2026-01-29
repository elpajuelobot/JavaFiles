import java.util.ArrayList;
import java.util.Scanner;

public class Tareas {
    public static void main(String[] args) {
        ArrayList<String> tareas = new ArrayList<>();

        boolean run = true;

        try (Scanner input = new Scanner(System.in)) {

            while (run) { 
                if (tareas.isEmpty()) {
                    System.out.println("\n No tienes ninguna tarea pendiente\n");
                }

                System.out.println("\nLista de tareas (1-Añadir/2-Eliminar/3-Ver lista/4-Salir):");
                int answer = input.nextInt();

                switch (answer) {
                    case 1 -> {
                        input.nextLine();
                        System.out.println("\nIntroduzca la tarea a añadir:");
                        String homework = input.nextLine();
                        tareas.add(homework);
                    }
                    case 2 -> {
                        if (!tareas.isEmpty()) {
                            for (int i = 0; i < tareas.size(); i++) {
                                System.out.println((i + 1) + ". " + tareas.get(i));
                            }
                            System.out.println("\nSeleccione la tarea a eliminar:");
                            int delete = input.nextInt();
                            if (delete > tareas.size() || delete <= 0) {
                                System.out.println("No existe dicha tarea.");
                            } else {
                                tareas.remove(delete - 1);
                                System.out.println("\nTarea eliminada\n");
                            }
                        }
                    }
                    case 3 -> {
                        for (int i = 0; i < tareas.size(); i++) {
                            System.out.println((i + 1) + ". " + tareas.get(i));
                        }
                    }
                    case 4 -> run = false;
                    default -> System.out.println("Introduce un número del 1-4 por favor");
                }
            }
        }
    }
}
