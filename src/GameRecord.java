import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class GameRecord {
    private String username;
    private LocalDateTime endedAt;
    private int correctAnswers;
    private int incorrectAnswers;

    public GameRecord (String username, LocalDateTime endedAt, int correctAnswers, int incorrectAnswers) {
        this.username = username;
        this.endedAt = endedAt;
        this.correctAnswers = correctAnswers;
        this.incorrectAnswers = incorrectAnswers;

    }

    public String getUsername() {
        return username;
    }

    public int getCorrectAnswers() {
        return correctAnswers;
    }

    public LocalDateTime getEndedAt() {
        return endedAt;
    }

    public int getIncorrectAnswers() {
        return incorrectAnswers;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        return username + " | " + endedAt.format(formatter) + " | Aciertos: " + correctAnswers + " | Fallos: " + incorrectAnswers;

    }

}
