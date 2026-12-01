import org.junit.jupiter.api.Test;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class QuestionBankTest {
    @Test
    void pedirCincoPreguntasDevuelveCinco(){

        ArrayList<Question> preguntas = QuestionBank.getRandomQuestions("Cómo educar a tu perro", 5);
        assertEquals(5, preguntas.size());

    }
    @Test
    void pedirMasDeLasQueHayDevuelveTodasLasDeLaCategoria() {

        ArrayList<Question> preguntas = QuestionBank.getRandomQuestions("Cómo educar a tu perro", 21);
        assertEquals(20, preguntas.size());
    }

}
