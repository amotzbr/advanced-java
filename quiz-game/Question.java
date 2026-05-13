import java.util.List;
import java.util.Collections;
//This class represent question structure (1 question 4 answers)
public class Question {
    private final String questionText;
    private final  List<String> choices;
    private final String correctAnswer;

    public Question(String questionText,List<String> choices,String correctAnswer){
        this.questionText=questionText;
        this.choices=choices;
        this.correctAnswer=correctAnswer;
        Collections.shuffle(this.choices);
    }

    public String getQuestionText() {
        return questionText;
    }

    public List<String> getChoices() {
        return choices;
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }
}
