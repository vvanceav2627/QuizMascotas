import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AnswerTest {

    @Test
    void isCorrectDevuelveTrueCuandoLaOpcionEsLaCorrecta() {
        Answer opcion = new Answer('B', "Redirigir la mordida", true);

        assertTrue(opcion.isCorrect());
    }

    @Test
    void isCorrectDevuelveFalseCuandoLaOpcionNoEsLaCorrecta() {
        Answer opcion = new Answer('A', "Castigarlo fuerte", false);

        assertFalse(opcion.isCorrect());
    }
    @Test
    void getLabelDevuelveLaLetraDeLaOpcion() {
        Answer opcion = new Answer('C', "Ignorarlo siempre", false);

        assertEquals('C', opcion.getLabel());
    }

}