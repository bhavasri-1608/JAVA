abstract class Question {
    String questionText;
    final int maximumMarks;
    Question(String questionText, int maximumMarks) {
        this.questionText = questionText;
        this.maximumMarks = maximumMarks;
    }
    abstract void evaluateAnswer();
    void displayQuestion() {
        System.out.println("Question: " + questionText);
        System.out.println("Maximum Marks: " + maximumMarks);
    }
}
class MCQ extends Question {
    MCQ(String questionText, int maximumMarks) {
        super(questionText, maximumMarks);
    }
    @Override
    void evaluateAnswer() {
        System.out.println("Evaluating Multiple Choice Answer");
    }
}
class Descriptive extends Question {
    Descriptive(String questionText, int maximumMarks) {
        super(questionText, maximumMarks);
    }
    @Override
    void evaluateAnswer() {
        System.out.println("Evaluating Descriptive Answer");
    }
}
public class abstract3 {
    public static void main(String[] args) {
        Question q1 = new MCQ("What is Java?", 5);
        Question q2 = new Descriptive("Explain OOP concepts", 10);
        q1.displayQuestion();
        q1.evaluateAnswer();
        q2.displayQuestion();
        q2.evaluateAnswer();
    }
}
