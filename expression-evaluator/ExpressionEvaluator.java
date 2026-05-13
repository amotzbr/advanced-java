/*this class taking care of analyzing the text
and calculate the result
*/




import  java.util.ArrayList;
public class ExpressionEvaluator {//Evaluate the result
    public static double evaluate(ArrayList<Token> expression) {
        NumberToken result;
        int i = 0;
        //Calculating  multiplication and division
        while (i < expression.size() - 2) {
            //Making sure we are not reaching the end or one before in order to use i+2
            Token left = expression.get(i);
            Token op = expression.get(i + 1);
            Token right = expression.get(i + 2);
            if ((op.toString().equals("*") || op.toString().equals("/"))
                    && left instanceof NumberToken && right instanceof NumberToken) {
                double rightVal = ((NumberToken) right).getValue();
                double leftVal = ((NumberToken) left).getValue();
                if (op.toString().equals("/") && rightVal == 0)//Divide by zero
                {
                    throw new ArithmeticException("Division by zero");
                }
                double val = op.toString().equals("*") ?//Multiply or divide
                        leftVal * rightVal :
                        leftVal / rightVal;
                result = new NumberToken(val);
                expression.remove(i + 2);//Removing the expressions we checked
                expression.remove(i + 1);//Important to remove them from i+2 to i to remove the correct
                expression.remove(i);
                expression.add(i, result);//Adding the result
            } else {//Case we need to keep checking the characters to get correct expression
                i += 2;
            }
        }
        //Calculating plus and minus
        i = 0;
        while (i < expression.size() - 2) {
            //Making sure we are not reaching the end or one before in order to use i+2
            Token left = expression.get(i);
            Token op = expression.get(i + 1);
            Token right = expression.get(i + 2);
            if ((op.toString().equals("+") || op.toString().equals("-"))
                    && left instanceof NumberToken && right instanceof NumberToken) {
                double val = op.toString().equals("+") ?//;Plus or minus
                        ((NumberToken) left).getValue() + ((NumberToken) right).getValue() :
                        ((NumberToken) left).getValue() - ((NumberToken) right).getValue();
                result = new NumberToken(val);
                expression.remove(i + 2);//Removing the expressions we checked
                expression.remove(i + 1);//Important to remove them from i+2 to i to remove the correct
                expression.remove(i);
                expression.add(i, result);//Adding the result
            } else {//Case we need to keep checking the characters to get correct expression
                i += 2;
            }
        }
        if (expression.get(0) instanceof NumberToken) {//If at the end we got a number
            double ultimateResult = ((NumberToken) expression.get(0)).getValue();
            return ultimateResult;
        } else {
            throw new IllegalArgumentException("Expression is invalid ");
        }
    }
    public static  ArrayList<Token> tokenize(String expression){//Analyzing the text
        ArrayList<Token> tokens = new ArrayList<>();
        String number = "";
        for (int i = 0; i < expression.length(); i++) {
            char currentChar = expression.charAt(i);
            if (i < expression.length() - 1) {
                char next = expression.charAt(i + 1);
                // '+','-','*','/' can not come right before '*'and '/'
                if ("+-*/".indexOf(currentChar) >= 0 && "*/".indexOf(next) >= 0) {
                    throw new IllegalArgumentException();
                }
            }
                        /*If we have  '+' or '-' in the first index it is a part of a number and also if
                        we have operator before*/
            if ((currentChar == '-' || currentChar == '+') && (i == 0 || "+-*/".indexOf(expression.charAt(i - 1)) >= 0)) {
                number += currentChar;//Keep building number
            }//Case its a number or "."
            else if (Character.isDigit((currentChar)) || currentChar == '.') {
                number += currentChar;//Keep building number
            } else if ("+-*/".indexOf(currentChar) >= 0)//Current char is operand
            {
                if (!number.isEmpty()) {
                    tokens.add(new NumberToken(Double.parseDouble(number)));//Add the number to tokens
                    number = ""; //Clear number
                }
                tokens.add(new OperatorToken(currentChar));//Add operator
            } else {
                throw new IllegalArgumentException();
            }

        }
        //Case of the last number for example: "5+3"->this case is to add the "3" after the "+"
        if (!number.isEmpty()) {
            tokens.add((new NumberToken(Double.parseDouble(number))));
        }
        return tokens;
    }
    public static String toggleSign(String userText)//Function to handle "+/-" button
    {
        //case text is empty do nothing
        if (userText.isEmpty()){
            return userText;
       }
        //Getting last operand index
     int lastOp=-1;
             for(int i=userText.length()-1;i>=0;i--){
                 char c=userText.charAt(i);
                 if(c=='+' ||c=='-' ||c=='*'||c=='/' )
                 {
                     lastOp=i;
                     break;
                 }
             }
        if (lastOp == -1)//No operand in the text entered->positive number
        {
            return "-" + userText;//Change it to minus
        }
        if (lastOp == 0 && userText.charAt(0) == '-') {//Minus at the beginning with one number
            return userText.substring(1);//Delete the minus

        }
        int lastMin = userText.lastIndexOf('-');//Index of last '-' appearance
        if (lastMin == lastOp)//If minus is the last operand
        {
            char before=userText.charAt(lastOp - 1);
            //If before the last '-' ,we have  '/' or '*' or '+' -> just cut the  last minus
            if (before == '/' || before == '*' || before== '+')
            {
                String beforeText = userText.substring(0, lastMin);//Cut until last minus(not include)
                String afterText = userText.substring(lastMin + 1);//Cut after last minus
                return beforeText + afterText;
            } else {//if before the minus we have '-'
                String beforeText = userText.substring(0, lastMin);
                String afterText = "+" + userText.substring(lastMin + 1);
                return beforeText + afterText;
            }
        }//Last min != last op - minus is not last operator
        if (userText.charAt(lastOp) == '+')//Last operand is '+'
        {
            //Change to minus
            String beforeText = userText.substring(0, lastOp);
            String afterText = "-" + userText.substring(lastOp + 1);
            return beforeText + afterText;
        }
        //Last operand is '*' or '/'
        if (userText.charAt(lastOp) == '*' || userText.charAt(lastOp) == '/') {
            String beforeText = userText.substring(0, lastOp + 1);//Keep the operand
            String afterText = "-" + userText.substring(lastOp + 1);
            return beforeText + afterText;

        }
    return userText;
    }

}
