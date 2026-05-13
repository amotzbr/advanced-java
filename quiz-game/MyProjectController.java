import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import java.io.IOException;
import java.util.*;
/*
  Name:Amotz Baruch
  MAMAN 13
  IMPORTANT INOFOMATION:
  I changed the font of the text format in a couple of places
  to enable hebrew i changed it to arial so it probably will work
  with every program bu if not just delete the lines the include "Arial,14"
 */

public class MyProjectController {

    @FXML
    private Button finishButton;

    @FXML
    private VBox questionsBox;

    @FXML
    private Button restartButton;
    private QuizGame quizGame;
    private QuestionRepository repository;
    private List<RadioButton>allRadioButtons=new ArrayList<>();
    private Map<RadioButton, String> originalTexts = new HashMap<>();
    private Map<Label, String> originalQuestionTexts = new HashMap<>();
    public void initialize() {
        try {
            repository = new QuestionRepository();
            repository.readFromFile("questions.txt");//Trying to read from the file
            quizGame = new QuizGame(repository.getQuestionsRepository());
            allRadioButtons.clear();//Clear buttons

            for (Question question : repository.getQuestionsRepository()) {
                VBox oneQuestionBox = new VBox(5);//Vbox for every question
                Label questionLabel = new Label(question.getQuestionText());//Putting question on label
                originalQuestionTexts.put(questionLabel, question.getQuestionText());//Saving to check answers later
                questionLabel.setFont(Font.font("Arial", 14));// Changing font to function with hebrew
                ToggleGroup group = new ToggleGroup();//Creating group for the radio buttons
                oneQuestionBox.getChildren().add(questionLabel);//Ordering questions box

                for (String choice : question.getChoices()) {
                    RadioButton rb = new RadioButton(choice);//Creating radio buttons with choices text
                    originalTexts.put(rb, choice);
                    rb.setToggleGroup(group);//Setting group for buttons of each question
                    rb.setFont(Font.font("Arial", 14));// Changing font to function with hebrew
                    oneQuestionBox.getChildren().add(rb);
                    allRadioButtons.add(rb);
                    rb.setOnAction(new EventHandler<ActionEvent>() {
                        @Override
                        public void handle(ActionEvent event) {
                            quizGame.setUserAnswers(question, choice);
                        }
                    });

                }
                questionsBox.getChildren().add(oneQuestionBox);
            }
        } catch (IOException e) {//Catch exception
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Can not read file");
            alert.setHeaderText(null);
            alert.setContentText(e.getMessage());
            alert.getDialogPane().lookup(".content.label").setStyle("-fx-font-family: 'Arial'; -fx-font-size: 14px;");
            alert.showAndWait();
            Platform.exit();
        }

    }
@FXML
        //Handle finish button
    void finishPressed(ActionEvent event){
        finishButton.setDisable(true);//Disabling finish button
        for (RadioButton rb : allRadioButtons) {
            rb.setDisable(true);
            Question q = quizGame.getQuestionByChoiceText(rb.getText());//Checking questions
            if(q != null && rb.getText().equals(q.getCorrectAnswer())){
                rb.setText(" (תשובה נכונה) "+rb.getText());
            }
        }
       double score=quizGame.getScore();//Calculating result
    Alert alert = new Alert(Alert.AlertType.INFORMATION);
    alert.setTitle("Test results");
    alert.setHeaderText(null);
    alert.setContentText(String.format("Your score is %.2f: ",score));
    alert.showAndWait();

    }
    @FXML
        //Handle restart button
    void restartPressed(ActionEvent event){
        finishButton.setDisable(false);//Activating buttons
        for(RadioButton rb : allRadioButtons){
            rb.setSelected(false);
            rb.setDisable(false);
            rb.setText(originalTexts.get(rb));//Clear the sign of correct answers
        }
        quizGame.restUserAnswers();
    }
}