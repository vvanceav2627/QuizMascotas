import java.time.LocalDateTime;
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

    public String pedirCategoria() {
        String opcion = "";
        while (!opcion.equals("1") && !opcion.equals("2")) {
            System.out.println("Elige una categoría:");
            System.out.println("1) Necesidades diarias del gato");
            System.out.println("2) Cómo educar a tu perro");
            System.out.print("Tu elección (1 o 2): ");
            opcion = scanner.nextLine().trim();
            if (!opcion.equals("1") && !opcion.equals("2")) {
                System.out.println("Debes escoger categoría 1 o 2. Vuelve a probar:");
            }
        }
        switch (opcion) {
            case "1":
                return "Necesidades diarias del gato";
            case "2":
                return "Cómo educar a tu perro";
            default:
                return "";
        }
    }

    private char pedirRespuesta() {
        char respuesta = ' ';
        while (respuesta != 'A' && respuesta != 'B' && respuesta != 'C') {
            System.out.print("Tu respuesta (A, B o C): ");
            String texto = scanner.nextLine().trim().toUpperCase();
            if (texto.length() == 1) {
                respuesta = texto.charAt(0);
            }
            if (respuesta != 'A' && respuesta != 'B' && respuesta != 'C') {
                System.out.println("Respuesta no válida. Escribe A, B o C.");
            }
        }
        return respuesta;
    }

    private void jugarPartida(String nombre, ArrayList<Question> preguntas) {
        int aciertos = 0;
        int fallos = 0;
        int erroresSeguidos = 0;

        for (Question pregunta : preguntas) {
            System.out.println(pregunta);
            char respuesta = pedirRespuesta();

            char correcta = ' ';
            for (Answer opcion : pregunta.getAnswers()) {
                if (opcion.isCorrect()) {
                    correcta = opcion.getLabel();
                }
            }

            if (respuesta == correcta) {
                System.out.println("Correcto");
                aciertos++;
                erroresSeguidos = 0;
            } else {
                System.out.println("Incorrecto");
                fallos++;
                erroresSeguidos++;
            }

            if (erroresSeguidos == 3) {
                System.out.println("GAME OVER");
                break;
            }
        }

        int respondidas = aciertos + fallos;
        double porcentaje = respondidas == 0 ? 0 : (aciertos * 100.0) / respondidas;
        System.out.println("Porcentaje de aciertos: " + String.format("%.2f", porcentaje) + "%");
        mostrarMensajeFinal(porcentaje);
        records.add(new GameRecord(nombre, LocalDateTime.now(), aciertos, fallos));
    }

    private void mostrarMensajeFinal(double porcentaje) {
        if (porcentaje == 100) {
            System.out.println("¡Perfecto! Sabes muchísimo sobre tenencia responsable.");
        } else if (porcentaje >= 67) {
            System.out.println("¡Excelente! Casi lo tienes dominado.");
        } else if (porcentaje >= 34) {
            System.out.println("¡Vas por buen camino! Sigue aprendiendo.");
        } else {
            System.out.println("¡A seguir practicando! Cada pregunta enseña algo.");
        }
    }

    private void mostrarEstadisticas() {
        System.out.println("===== ESTADÍSTICAS DE TODAS LAS PARTIDAS =====");
        if (records.isEmpty()) {
            System.out.println("No hay partidas jugadas.");
            return;
        }
        for (GameRecord record : records) {
            System.out.println(record);
        }
    }

    public void jugar() {
        boolean otraPartida = true;

        while (otraPartida) {
            String nombre = pedirNombre();
            int cantidad = pedirNumeroPreguntas();
            String categoria = pedirCategoria();
            ArrayList<Question> preguntas = QuestionBank.getRandomQuestions(categoria, cantidad);

            jugarPartida(nombre, preguntas);

            System.out.print("¿Quieres jugar otra vez? (S/N): ");
            String respuesta = scanner.nextLine().trim().toUpperCase();
            otraPartida = respuesta.equals("S");
        }

        mostrarEstadisticas();
    }
}






