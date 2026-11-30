import java.util.ArrayList;
import java.util.Scanner;

public class QuizEngine {

    private Scanner scanner = new Scanner(System.in);
    private ArrayList<GameRecord> records = new ArrayList<>();

    private String pedirNombre() {
        System.out.println("Escribe tu nombre: ");
        return scanner.nextLine();
    }

    private int pedirNumeroPreguntas() {
        int numero = 0;
        while (numero < 5) {
            System.out.println("Indica numero de preguntas a responder (mínimo 5): ");
            try {
                numero = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                numero = 0;
            }
            if (numero < 5) {
                System.out.println("Debes responder al menos 5 preguntas. Inténtalo de nuevo.");
            }
        }
        return numero;
    }
}



