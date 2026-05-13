import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class QuestionRepository {
    private List<Question> questions;

    public QuestionRepository() {
        questions = new ArrayList<>();//initialize
    }

    public List<Question> getQuestionsRepository() {
        return questions;
    }

    public void readFromFile(String fileName) throws IOException {
        Scanner scan = new Scanner(new File(fileName));
        while (scan.hasNextLine()) {//As long as still has text in the file
            String questionText = nextNonEmptyLine(scan);
            if (questionText == null)
                break;
            //Gathering questions and answers
            String correctAnswer = nextNonEmptyLine(scan);
            String secondAnswer = nextNonEmptyLine(scan);
            String thirdAnswer = nextNonEmptyLine(scan);
            String fourthAnswer = nextNonEmptyLine(scan);
            if (correctAnswer == null || secondAnswer == null || thirdAnswer == null || fourthAnswer == null)
                throw new IOException("File is not valid either missing lines or the file structure is incorrect");
            List<String> choices = new ArrayList<>();//Creating list with the choices
            choices.add(correctAnswer);
            choices.add(secondAnswer);
            choices.add(thirdAnswer);
            choices.add(fourthAnswer);
            //Creating new question with the constructor (shuffle in the constructor)
            questions.add(new Question(questionText, choices, correctAnswer));
        }
        scan.close();
        if (questions.isEmpty())
            throw new IOException("File is  empty or contain no valid questions");


    }
    //Function to find to nextNonEmptyLine
    private String nextNonEmptyLine(Scanner scan)
    {
        while (scan.hasNextLine()){
            String line=scan.nextLine().trim();//delete white spaces (from the beginning and the end)
            if (!line.isEmpty()) {
                return line;
            }
        }
        return  null;
    }
}