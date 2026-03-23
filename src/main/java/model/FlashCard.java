package model;

public class FlashCard {
    private String question;
    private String answer;
    private int correctCount = 0;
    private int wrongCount = 0;

    public FlashCard(String question, String answer) {
        this.question = question;
        this.answer = answer;
    }

    public String getQuestion() {
        return question;
    }

    public String getAnswer() {
        return answer;
    }

    public void correct() {
        correctCount++;
    }

    public void wrong() {
        wrongCount++;
    }

    public int getCorrectCount() {
        return correctCount;
    }

    public int getWrongCount() {
        return wrongCount;
    }
}
