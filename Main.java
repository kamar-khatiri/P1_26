import java.util.Scanner;

public class Main {
/*=== GESTOR DE TAREAS ===
1. Añadir una nueva tarea
2. Ver todas mis tareas
3. Actualizar el estado de una tarea
4. Borrar una tarea
5. Salir del programa
Elige una opción: */

    public static void main(String[] args) {
        int op = 0;
        boolean cond = true;
        Scanner entrada = new Scanner(System.in);

        System.out.println("=== GESTOR DE TAREAS ===\n" +
                "1. Añadir una nueva tarea\n" +
                "2. Ver todas mis tareas\n" +
                "3. Actualizar el estado de una tarea\n" +
                "4. Borrar una tarea\n" +
                "5. Salir del programa\n" +
                "Elige una opción: ");
        op = entrada.nextInt();
        while(cond){
            switch (op) {
                case 1:
                    System.out.println("Añadir una nueva tarea");
                    break;
                case 2:
                    System.out.println("Ver todas mis tareas");
                    break;
                case 3:
                    System.out.println("Actualizar el estado de una tarea");
                    break;
                case 4:
                    System.out.println("Borrar una tarea");
                    break;
                case 5:
                    cond = false;
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción no válida. Por favor, elige una opción válida.");
                    break;
            }

            if(cond){
                System.out.println("=== GESTOR DE TAREAS ===\n" +
                        "1. Añadir una nueva tarea\n" +
                        "2. Ver todas mis tareas\n" +
                        "3. Actualizar el estado de una tarea\n" +
                        "4. Borrar una tarea\n" +
                        "5. Salir del programa\n" +
                        "Elige una opción: ");
                op = entrada.nextInt(); 
            }
        }
        entrada.close();
    }
}
