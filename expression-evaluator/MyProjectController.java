import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import java.util.ArrayList;

/*

MAMAN 13
NAME:AMOTZ BARUCH

This class controls the gui in this class
we create buttons and making sure there functionality
Also we are interacting with the textField and the GridPane we created on Scene builder
Important rules for the calculator:
The calculator respects operator precedence
2 operands one after another is legal (for example:press'-' and then '-' legal and works)

 */
public class MyProjectController {

    @FXML
    private GridPane grid;

    @FXML
    private TextField text;
    Button pressed = new Button();

    public void initialize() {
        text.setStyle("-fx-font-size: 28px;");//Making text field bigger
        String[][] btns = {{"7", "8", "9", "+"},
                {"4", "5", "6", "-"}, //buttons matrix
                {"1", "2", "3", "*"},
                {"0", "+/-", "Delete", "/"},
                {"=", ".", " ", " "},
        };
        for (int row = 0; row < btns.length; row++) {
            for (int col = 0; col < btns[row].length; col++) {
                String btnText = btns[row][col];
                if (!btnText.equals(" ")) //Don't create the empty buttons its just because the matrix is 5*4
                {
                    Button btn = new Button(btnText);//Create button
                    //Arranging buttons and adding to grid
                    btn.setPrefSize(grid.getPrefWidth() / btns[row].length, grid.getPrefHeight() / btns.length);
                    grid.add(btn, col, row);
                    btn.setOnAction(new EventHandler<ActionEvent>() {
                        @Override
                        public void handle(ActionEvent event) {
                            handleButton(event);
                        }

                    });
                }
            }
        }
    }

    private void handleButton(ActionEvent event) {
        pressed = (Button) event.getSource();
        switch (pressed.getText()) {
            case "+":
            case "*":
            case "/":
            case "-":
            case ".":
                text.setText((text.getText()) + pressed.getText());//Current text+input
                break;
            case "Delete":
                text.setText("");
                break;
            case "+/-":
                text.setText(ExpressionEvaluator.toggleSign(text.getText()));
                break;

            case "=":
                try {
                   ArrayList<Token> arr =ExpressionEvaluator.tokenize(text.getText());//Tokenizing text
                    double result = ExpressionEvaluator.evaluate(arr);//Evaluating result
                    if (result == (int) result)//It is an integer no need for "."
                    {
                        text.setText(Integer.toString((int) result));
                    } else {
                        text.setText("" + result);
                    }
                } catch (ArithmeticException e) {
                    text.setText(e.getMessage());
                } catch (Exception e) {
                    text.setText("INVALID TEXT");
                }
                break;
            default://Number case - just add the number
                text.setText(text.getText()+pressed.getText());

        }


    }
}
