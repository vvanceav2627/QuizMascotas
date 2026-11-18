public class Question {
    private String text;
    private String category;
    private Answer[] answers;

    public Question(String text, String category, Answer[] answers) {
        this.text = text;
        this.category = category;
        this.answers = answers;
    }

    public String getText() {
        return text;
    }

    public String getCategory() {
        return category;
    }

    public Answer[] getAnswers() {
        return answers;
    }

    @Override
    public String toString() {
        String result = "[" + category + "]" + text + "\n";

    for (int i = 0; i < answers.length; i++) {
        result += answers[i] + "\n";
    }
     return result;
    }
}
