public class Answer {
    private char label;
    private String text;
    private boolean correct;

    public Answer (char label, String text, boolean correct) {
        this.label = label;
        this.text = text;
        this.correct = correct;
    }

    public char getLabel(){
        return label;
    }

    public String getText() {
        return text;
    }

    public boolean isCorrect() {
        return correct;
    }

    @Override
    public String toString() {
        return label + ")" + text;
    }

}
