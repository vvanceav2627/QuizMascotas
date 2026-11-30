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
            System.out.println(" Elige una categoría: ");
            System.out.println("1) Necesidades diarias del gato");
            System.out.println("2) Cómo educar a tu perro");
            System.out.print("Tu elección (1 o 2): ");
            opcion = scanner.nextLine().trim();
            if (!opcion.equals("1") && !opcion.equals("2")) {
                System.out.println(" Debes escoger categoria 1 o 2. Vuelve a probar:");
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
            System.out.println(" Tu respuesta (A, B o C) :");
            String texto = scanner.nextLine().trim().toUpperCase();
            if (texto.length() == 1) {
                respuesta = texto.charAt(0);
            }
            if (respuesta != 'A' && respuesta != 'B' && respuesta != 'C') {
                System.out.println(" Respuesta no valida. Esribe A, B o C.");
            }
        }
        return respuesta;
    }

    private void jugarPartida(ArrayList<Question> preguntas){
        int aciertos = 0;
        int fallos = 0;
        int erroresSeguidos = 0;
        for (Question pregunta : preguntas){
            System.out.println(pregunta);
            char respuesta = pedirRespuesta();
        char correcta = ' ';
        for( Answer opcion : pregunta.getAnswers()){
            if(opcion.isCorrect()){
                correcta = opcion.getLabel();
            }
            if (respuesta == correcta) {
                System.out.println("Correcto");
                aciertos++;
            }else {
                System.out.println("Incorrecto");
                fallos++;
                erroresSeguidos++;
            }
            if (erroresSeguidos == 3) {
                System.out.println("Game Over");
                break;
            }

                }
            }

        }
    }













