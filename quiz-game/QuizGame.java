import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class QuizGame {
    private List<Question> questions;
    private Map<Question, String> userAnswers = new HashMap<>();

    public QuizGame(List<Question> questions) {
        this.questions=questions;
    }

    public void setUserAnswers(Question q , String answer) {
       userAnswers.put(q,answer);
    }
    public double getScore(){
        int correct=0;
        for(Question q:questions){
            if(q.getCorrectAnswer().equals(userAnswers.get(q))){
                correct++;
            }
        }
        return ((double) correct/questions.size())*100;
    }
    public void restUserAnswers()
    {
        userAnswers.clear();
    }
    public Map<Question,String> getUserAnswers(){
        return userAnswers;
    }
    public Question getQuestionByChoiceText(String text){
        for (Question q : questions){
            if(q.getChoices().contains(text)){
                return q;
            }
        }
        return null;
    }
}