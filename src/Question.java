public class Question {
    private String text;
    private String category;
    private Answer[] answers;

    public Question(String text, String category, Answer[] answers) {
        this.text = text;
        this.category = category;
        this.answers = answers;
    }
}
